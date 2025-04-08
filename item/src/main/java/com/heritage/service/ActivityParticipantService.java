package com.heritage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heritage.entity.ActivityParticipant;
import java.util.Map;

public interface ActivityParticipantService extends IService<ActivityParticipant> {
    void joinActivity(Long activityId, Long userId);
    
    // 获取报名列表（包含用户信息）
    IPage<Map<String, Object>> getParticipantsList(Long activityId, String keyword, Integer status, Integer page, Integer pageSize);
    
    // 更新报名状态
    boolean updateParticipantStatus(Long activityId, Long userId, Integer status);
    
    // 统计活动的有效报名人数
    int countActiveParticipants(Long activityId);
}