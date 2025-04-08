package com.heritage.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.common.Result;
import com.heritage.entity.CulturalActivity;
import com.heritage.entity.User;
import com.heritage.service.ActivityParticipantService;
import com.heritage.service.CulturalActivityService;
import com.heritage.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminActivityController {

    @Autowired
    private CulturalActivityService activityService;

    @Autowired
    private ActivityParticipantService participantService;

    @Autowired
    private UserService userService;

    // 活动列表
    @GetMapping("/activities")
    public Result<Map<String, Object>> getActivityList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        
        // 确保页码从1开始
        if (page < 1) {
            page = 1;
        }
        
        // 限制每页大小在合理范围内
        if (pageSize < 1 || pageSize > 50) {
            pageSize = 10;
        }

        IPage<CulturalActivity> pageResult = activityService.searchActivities(keyword, category, status, sort, page, pageSize);
        
        // 打印日志以便调试
        System.out.println("查询参数: keyword=" + keyword + ", category=" + category + ", status=" + status + 
                          ", sort=" + sort + ", page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询结果: total=" + pageResult.getTotal() + ", current=" + pageResult.getCurrent() + 
                          ", size=" + pageResult.getSize() + ", pages=" + pageResult.getPages());

        List<String> categories = Arrays.asList("展览展示", "技艺体验", "讲座论坛", "文化节庆");

        Map<String, Object> data = new HashMap<>();
        data.put("activities", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("categories", categories);
        return Result.success(data);
    }

    // 活动类型
    @GetMapping("/activities/categories")
    public Result<Map<String, Object>> getCategories() {
        List<String> categories = Arrays.asList("展览展示", "技艺体验", "讲座论坛", "文化节庆");
        Map<String, Object> data = new HashMap<>();
        data.put("categories", categories);
        return Result.success(data);
    }

    // 活动详情
    @GetMapping("/activities/{id}")
    public Result<CulturalActivity> getActivityDetail(@PathVariable Long id) {
        CulturalActivity activity = activityService.getById(id);
        if (activity == null) {
            return Result.error(404, "活动不存在");
        }
        return Result.success(activity);
    }
    
    // 新增活动
    @PostMapping("/activities/add")
    public Result<?> addActivity(@RequestBody CulturalActivity activity) {
        // 基本参数校验
        if (activity.getTitle() == null || activity.getTitle().trim().isEmpty()) {
            return Result.error(2025, "活动标题不能为空");
        }
        if (activity.getDescription() == null || activity.getDescription().trim().isEmpty()) {
            return Result.error(2025, "活动描述不能为空");
        }
        if (activity.getStartTime() == null) {
            return Result.error(2025, "开始时间不能为空");
        }
        if (activity.getEndTime() == null) {
            return Result.error(2025, "结束时间不能为空");
        }
        if (activity.getLocation() == null || activity.getLocation().trim().isEmpty()) {
            return Result.error(2025, "活动地点不能为空");
        }
        if (activity.getMaxParticipants() == null || activity.getMaxParticipants() <= 0) {
            return Result.error(2025, "活动容量必须大于0");
        }
        if (activity.getCategory() == null || activity.getCategory().trim().isEmpty()) {
            return Result.error(2025, "活动类别不能为空");
        }
        if (activity.getOrganizer() == null || activity.getOrganizer().trim().isEmpty()) {
            return Result.error(2025, "主办方不能为空");
        }
        
        // 设置初始值
        if (activity.getCurrentParticipants() == null) {
            activity.setCurrentParticipants(0); // 默认初始报名人数为0
        }
        if (activity.getStatus() == null) {
            activity.setStatus(0); // 默认状态为未开始
        }
        
        boolean success = activityService.save(activity);
        
        if (success) {
            return Result.success("添加活动成功");
        } else {
            return Result.error(500, "添加活动失败");
        }
    }

    // 更新活动
    @PutMapping("/activities/{id}")
    public Result<?> updateActivity(@PathVariable Long id, @RequestBody CulturalActivity activity) {
        // 检查活动是否存在
        CulturalActivity existingActivity = activityService.getById(id);
        if (existingActivity == null) {
            return Result.error(404, "活动不存在");
        }

        // 设置ID
        activity.setId(id);

        // 基本参数校验
        if (activity.getTitle() == null || activity.getTitle().trim().isEmpty()) {
            return Result.error(2025, "活动标题不能为空");
        }
        if (activity.getDescription() == null || activity.getDescription().trim().isEmpty()) {
            return Result.error(2025, "活动描述不能为空");
        }
        if (activity.getStartTime() == null) {
            return Result.error(2025, "开始时间不能为空");
        }
        if (activity.getEndTime() == null) {
            return Result.error(2025, "结束时间不能为空");
        }
        if (activity.getLocation() == null || activity.getLocation().trim().isEmpty()) {
            return Result.error(2025, "活动地点不能为空");
        }
        if (activity.getMaxParticipants() == null || activity.getMaxParticipants() <= 0) {
            return Result.error(2025, "活动容量必须大于0");
        }
        if (activity.getCategory() == null || activity.getCategory().trim().isEmpty()) {
            return Result.error(2025, "活动类别不能为空");
        }
        if (activity.getOrganizer() == null || activity.getOrganizer().trim().isEmpty()) {
            return Result.error(2025, "主办方不能为空");
        }

        // 特殊字段处理
        if (activity.getCurrentParticipants() == null) {
            activity.setCurrentParticipants(existingActivity.getCurrentParticipants());
        }
        
        // 检查活动容量是否小于当前报名人数
        if (activity.getMaxParticipants() < activity.getCurrentParticipants()) {
            return Result.error(2025, "活动容量不能小于当前报名人数");
        }

        boolean success = activityService.updateById(activity);
        
        if (success) {
            return Result.success("更新活动成功");
        } else {
            return Result.error(500, "更新活动失败");
        }
    }

    // 删除活动
    @DeleteMapping("/activities/{id}")
    public Result<?> deleteActivity(@PathVariable Long id) {
        // 检查活动是否存在
        CulturalActivity activity = activityService.getById(id);
        if (activity == null) {
            return Result.error(404, "活动不存在");
        }

        // 检查活动状态
        if (activity.getStatus() == 1) { // 假设1表示进行中
            return Result.error(2025, "无法删除进行中的活动");
        }

//        // 检查是否有人报名
//        if (activity.getCurrentParticipants() > 0) {
//            return Result.error(2025, "已有用户报名，无法删除活动");
//        }

        boolean success = activityService.removeById(id);
        
        if (success) {
            return Result.success("删除活动成功");
        } else {
            return Result.error(500, "删除活动失败");
        }
    }

    // 获取活动报名列表
    @GetMapping("/activities/{activityId}/participants")
    public Result<Map<String, Object>> getActivityParticipants(
            @PathVariable Long activityId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        // 检查活动是否存在
        CulturalActivity activity = activityService.getById(activityId);
        if (activity == null) {
            return Result.error(2404, "活动不存在");
        }

        // 获取报名列表
        IPage<Map<String, Object>> pageResult = participantService.getParticipantsList(activityId, keyword, status, page, pageSize);

        Map<String, Object> data = new HashMap<>();
        data.put("participants", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());

        return Result.success(data);
    }

    // 更新报名状态
    @PutMapping("/activities/{activityId}/participants/{userId}")
    public Result<?> updateParticipantStatus(
            @PathVariable Long activityId,
            @PathVariable Long userId,
            @RequestBody Map<String, Integer> body) {

        // 检查活动是否存在
        CulturalActivity activity = activityService.getById(activityId);
        if (activity == null) {
            return Result.error(2404, "活动不存在");
        }

        // 检查用户是否存在
        if (userService.getById(userId) == null) {
            return Result.error(2404, "用户不存在");
        }

        Integer status = body.get("status");
        if (status == null || (status != 1 && status != 2)) {
            return Result.error(2400, "无效的状态值");
        }

        // 更新报名状态
        boolean success = participantService.updateParticipantStatus(activityId, userId, status);
        
        if (success) {
            // 更新活动当前参与人数
            int currentParticipants = participantService.countActiveParticipants(activityId);
            activity.setCurrentParticipants(currentParticipants);
            activityService.updateById(activity);
            
            return Result.success("更新成功");
        } else {
            return Result.error(500, "更新失败");
        }
    }
}