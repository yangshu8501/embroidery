package com.heritage.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.common.Result;
import com.heritage.entity.Video;
import com.heritage.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理端接口
 */
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminTeacherController {

    @Autowired
    private  VideoService videoService;

    // 视频列表
    @GetMapping("/videos")
    public Result<Map<String, Object>> getVideoList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String heritageItem,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "1") Long userId) {

        IPage<Video> pageResult = videoService.newSearchVideos(keyword, category, heritageItem, sort, page, 12,userId);
        List<String> categories = Arrays.asList("技艺教学", "制作过程", "文化讲解", "活动记录");

        Map<String, Object> data = new HashMap<>();
        data.put("videos", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("categories", categories);

        return Result.success(data);
    }

    // 视频详情
    @GetMapping("/videos/{id}")
    public Result<Video> getVideoDetail(@PathVariable Long id) {
        Video video = videoService.getById(id);
        if (video == null) {
            return Result.error(404, "视频不存在");
        }
        return Result.success(video);
    }

    // 添加视频
    @PostMapping("/videos/add")
    public Result<?> addVideo(@RequestBody Video video) {
        // 参数校验
        if (video.getTitle() == null || video.getTitle().trim().isEmpty()) {
            return Result.error(2025, "视频标题不能为空");
        }
        if (video.getDescription() == null || video.getDescription().trim().isEmpty()) {
            return Result.error(2025, "视频描述不能为空");
        }
        if (video.getVideoUrl() == null || video.getVideoUrl().trim().isEmpty()) {
            return Result.error(2025, "视频地址不能为空");
        }
        if (video.getCoverImage() == null || video.getCoverImage().trim().isEmpty()) {
            return Result.error(2025, "封面图不能为空");
        }
        if (video.getCategory() == null || video.getCategory().trim().isEmpty()) {
            return Result.error(2025, "视频类别不能为空");
        }
        if (video.getHeritageItem() == null || video.getHeritageItem().trim().isEmpty()) {
            return Result.error(2025, "刺绣项目不能为空");
        }
        if (video.getInheritor() == null || video.getInheritor().trim().isEmpty()) {
            return Result.error(2025, "传承人不能为空");
        }

        // 设置默认值
        video.setViewCount(0);
        video.setLikeCount(0);
        video.setCreateTime(LocalDateTime.now());
        video.setUpdateTime(LocalDateTime.now());
        if (video.getStatus() == null) {
            video.setStatus(0); // 默认未发布
        }

        boolean success = videoService.save(video);
        return success ? Result.success("添加成功") : Result.error(500, "添加失败");
    }

    // 更新视频
    @PutMapping("/videos/{id}")
    public Result<?> updateVideo(@PathVariable Long id, @RequestBody Video video) {
        // 检查是否存在
        Video existingVideo = videoService.getById(id);
        if (existingVideo == null) {
            return Result.error(404, "视频不存在");
        }

        // 参数校验
        if (video.getTitle() == null || video.getTitle().trim().isEmpty()) {
            return Result.error(2025, "视频标题不能为空");
        }
        if (video.getDescription() == null || video.getDescription().trim().isEmpty()) {
            return Result.error(2025, "视频描述不能为空");
        }
        if (video.getVideoUrl() == null || video.getVideoUrl().trim().isEmpty()) {
            return Result.error(2025, "视频地址不能为空");
        }
        if (video.getCoverImage() == null || video.getCoverImage().trim().isEmpty()) {
            return Result.error(2025, "封面图不能为空");
        }
        if (video.getCategory() == null || video.getCategory().trim().isEmpty()) {
            return Result.error(2025, "视频类别不能为空");
        }
        if (video.getHeritageItem() == null || video.getHeritageItem().trim().isEmpty()) {
            return Result.error(2025, "刺绣项目不能为空");
        }
        if (video.getInheritor() == null || video.getInheritor().trim().isEmpty()) {
            return Result.error(2025, "传承人不能为空");
        }

        // 设置ID和更新时间
        video.setId(id);
        video.setUpdateTime(LocalDateTime.now());
        // 保持原有的创建时间和统计数据
        video.setCreateTime(existingVideo.getCreateTime());
        video.setViewCount(existingVideo.getViewCount());
        video.setLikeCount(existingVideo.getLikeCount());

        boolean success = videoService.updateById(video);
        return success ? Result.success("更新成功") : Result.error(500, "更新失败");
    }

    // 删除视频
    @DeleteMapping("/videos/{id}")
    public Result<?> deleteVideo(@PathVariable Long id) {
        Video video = videoService.getById(id);
        if (video == null) {
            return Result.error(404, "视频不存在");
        }

        boolean success = videoService.removeById(id);
        return success ? Result.success("删除成功") : Result.error(500, "删除失败");
    }
}
