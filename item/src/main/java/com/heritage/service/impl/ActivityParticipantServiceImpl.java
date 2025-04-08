package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.ActivityParticipant;
import com.heritage.entity.CulturalActivity;
import com.heritage.entity.User;
import com.heritage.mapper.ActivityParticipantMapper;
import com.heritage.mapper.UserMapper;
import com.heritage.service.ActivityParticipantService;
import com.heritage.service.CulturalActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityParticipantServiceImpl extends ServiceImpl<ActivityParticipantMapper, ActivityParticipant> implements ActivityParticipantService {

    private final CulturalActivityService activityService;
    @Autowired
    private UserMapper userMapper;

    @Override
    @Transactional
    public void joinActivity(Long activityId, Long userId) {
        // 检查活动是否存在
        CulturalActivity activity = activityService.getById(activityId);
        if (activity == null) {
            throw new RuntimeException("活动不存在");
        }

        // 检查活动状态
        if (activity.getStatus() != 0) {
            throw new RuntimeException("活动已开始");
        }

        // 检查是否已报名
        long count = lambdaQuery()
                .eq(ActivityParticipant::getActivityId, activityId)
                .eq(ActivityParticipant::getUserId, userId)
                .eq(ActivityParticipant::getStatus, 1)
                .count();
        if (count > 0) {
            throw new RuntimeException("您已报名该活动");
        }

        // 检查人数是否已满
        long participantCount = lambdaQuery()
                .eq(ActivityParticipant::getActivityId, activityId)
                .eq(ActivityParticipant::getStatus, 1)
                .count();
        if (participantCount >= activity.getMaxParticipants()) {
            throw new RuntimeException("活动名额已满");
        }

        // 创建报名记录
        ActivityParticipant participant = new ActivityParticipant();
        participant.setActivityId(activityId);
        participant.setUserId(userId);
        participant.setStatus(1);
        save(participant);
        activityService.saveC(activity);
    }

    @Override
    public IPage<Map<String, Object>> getParticipantsList(Long activityId, String keyword, Integer status, Integer page, Integer pageSize) {
        // 创建分页对象
        Page<ActivityParticipant> participantPage = new Page<>(page, pageSize);
        
        // 构建查询条件
        QueryWrapper<ActivityParticipant> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("activity_id", activityId);
        
        // 如果有状态筛选
        if (status != null) {
            queryWrapper.eq("status", status);
        }
        
        // 执行分页查询
        IPage<ActivityParticipant> participantIPage = this.page(participantPage, queryWrapper);
        
        // 获取所有用户ID
        List<Long> userIds = participantIPage.getRecords().stream()
                .map(ActivityParticipant::getUserId)
                .collect(Collectors.toList());
        
        // 查询用户信息
        QueryWrapper<User> userWrapper = new QueryWrapper<>();
        if(userIds.size() != 0){
            userWrapper.in("id", userIds);
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            userWrapper.and(w -> w
                    .like("username", keyword)
                    .or()
                    .like("nickname", keyword)
                    .or()
                    .like("email", keyword)
            );
        }
        List<User> users = userMapper.selectList(userWrapper);
        
        // 构建用户ID到用户信息的映射
        Map<Long, User> userMap = users.stream()
                .collect(Collectors.toMap(User::getId, user -> user));
        
        // 转换结果为Map格式
        IPage<Map<String, Object>> resultPage = new Page<>(page, pageSize, participantIPage.getTotal());
        List<Map<String, Object>> records = participantIPage.getRecords().stream()
                .map(participant -> {
                    Map<String, Object> record = new HashMap<>();
                    User user = userMap.get(participant.getUserId());
                    if (user != null) {
                        record.put("userId", user.getId());
                        record.put("username", user.getUsername());
                        record.put("nickname", user.getNickname());
                        record.put("email", user.getEmail());
                        record.put("avatar", user.getAvatar());
                    }
                    record.put("status", participant.getStatus());
                    record.put("createTime", participant.getCreateTime());
                    record.put("updateTime", participant.getUpdateTime());
                    return record;
                })
                .collect(Collectors.toList());
        
        resultPage.setRecords(records);
        return resultPage;
    }

    @Override
    @Transactional
    public boolean updateParticipantStatus(Long activityId, Long userId, Integer status) {
        // 构建更新条件
        QueryWrapper<ActivityParticipant> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("activity_id", activityId)
                   .eq("user_id", userId);
        
        // 查找报名记录
        ActivityParticipant participant = this.getOne(queryWrapper);
        if (participant == null) {
            return false;
        }
        
        // 更新状态
        participant.setStatus(status);
        return this.updateById(participant);
    }

    @Override
    public int countActiveParticipants(Long activityId) {
        // 统计状态为1（已报名）的记录数
        QueryWrapper<ActivityParticipant> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("activity_id", activityId)
                   .eq("status", 1);
        
        return Math.toIntExact(this.count(queryWrapper));
    }
}