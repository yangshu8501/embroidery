package com.heritage.controller;

import com.heritage.common.Result;
import com.heritage.entity.User;
import com.heritage.service.ActivityParticipantService;
import com.heritage.service.CulturalActivityService;
import com.heritage.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final CulturalActivityService activityService;
    private final ActivityParticipantService participantService;
    private final UserService userService;

    @PostMapping("/{id}/join")
    public Result<Boolean> joinActivity(@PathVariable Long id) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return Result.error("请先登录");
        }
        participantService.joinActivity(id, currentUser.getId());
        return Result.success(true);
    }
}