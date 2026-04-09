package com.heritage.controller;

import com.heritage.common.Result;
import com.heritage.entity.CulturalActivity;
import com.heritage.entity.User;
import com.heritage.service.ActivityParticipantService;
import com.heritage.service.CulturalActivityService;
import com.heritage.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final CulturalActivityService activityService;
    private final ActivityParticipantService participantService;
    private final UserService userService;

    // ================== 你原来的代码，完全不动 ==================
    @PostMapping("/{id}/join")
    public Result<Boolean> joinActivity(@PathVariable Long id) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return Result.error("请先登录");
        }
        participantService.joinActivity(id, currentUser.getId());
        return Result.success(true);
    }

    // ================== 只新增这 2 个接口！不冲突！ ==================
    /**
     * 发布活动（前端用）
     */
    @PostMapping("/publish")
    public Result<?> publish(@RequestBody CulturalActivity activity) {
        User currentUser = userService.getCurrentUser();
        activity.setUserId(currentUser.getId());

        activity.setCreateTime(LocalDateTime.now());
        activity.setUpdateTime(LocalDateTime.now());
        activity.setCurrentParticipants(0);
        activity.setStatus(0);
        activityService.save(activity);
        return Result.success("发布成功");
    }

    /**
     * 删除活动（前端用）
     */
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        activityService.removeById(id);
        return Result.success("删除成功");
    }
}