package com.heritage.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.common.Result;
import com.heritage.entity.Inheritor;
import com.heritage.service.InheritorService;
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
public class AdminInheritorsController {

    @Autowired
    private InheritorService inheritorService;

    // 传承人列表
    @GetMapping("/inheritors")
    public Result<Map<String, Object>> getInheritorList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String title,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "1") Long userId) {

        IPage<Inheritor> pageResult = inheritorService.newSearchInheritors(keyword, region, title, sort, page, 12,userId);
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");

        Map<String, Object> data = new HashMap<>();
        data.put("inheritors", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("regions", regions);

        return Result.success(data);
    }

    // 传承人详情
    @GetMapping("/inheritors/{id}")
    public Result<Inheritor> getInheritorDetail(@PathVariable Long id) {
        Inheritor inheritor = inheritorService.getById(id);
        if (inheritor == null) {
            return Result.error(404, "传承人不存在");
        }
        return Result.success(inheritor);
    }

    // 地区
    @GetMapping("/regions")
    public Result<Map<String, Object>> getRegions() {
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");
        Map<String, Object> data = new HashMap<>();
        data.put("regions", regions);
        return Result.success(data);
    }

    // 添加传承人
    @PostMapping("/inheritors/add")
    public Result<?> addInheritor(@RequestBody Inheritor inheritor) {
        // 参数校验
        if (inheritor.getAvatar() == null || inheritor.getAvatar().trim().isEmpty()) {
            return Result.error(2025, "头像不能为空");
        }
        if (inheritor.getName() == null || inheritor.getName().trim().isEmpty()) {
            return Result.error(2025, "姓名不能为空");
        }
        if (inheritor.getGender() == null || inheritor.getGender().trim().isEmpty()) {
            return Result.error(2025, "性别不能为空");
        }
        if (inheritor.getAge() == null || inheritor.getAge() < 18 || inheritor.getAge() > 100) {
            return Result.error(2025, "年龄必须在18-100岁之间");
        }
        if (inheritor.getRegion() == null || inheritor.getRegion().trim().isEmpty()) {
            return Result.error(2025, "地区不能为空");
        }
        if (inheritor.getHeritageItem() == null || inheritor.getHeritageItem().trim().isEmpty()) {
            return Result.error(2025, "非遗项目不能为空");
        }
        if (inheritor.getTitle() == null || inheritor.getTitle().trim().isEmpty()) {
            return Result.error(2025, "称号不能为空");
        }

        // 设置默认值
        inheritor.setCreateTime(LocalDateTime.now());
        inheritor.setUpdateTime(LocalDateTime.now());
        if (inheritor.getStatus() == null) {
            inheritor.setStatus(1); // 默认启用
        }

        boolean success = inheritorService.save(inheritor);
        return success ? Result.success("添加成功") : Result.error(500, "添加失败");
    }

    // 更新传承人
    @PutMapping("/inheritors/{id}")
    public Result<?> updateInheritor(@PathVariable Long id, @RequestBody Inheritor inheritor) {
        // 检查是否存在
        Inheritor existingInheritor = inheritorService.getById(id);
        if (existingInheritor == null) {
            return Result.error(404, "传承人不存在");
        }

        // 参数校验
        if (inheritor.getName() == null || inheritor.getName().trim().isEmpty()) {
            return Result.error(2025, "姓名不能为空");
        }
        if (inheritor.getGender() == null || inheritor.getGender().trim().isEmpty()) {
            return Result.error(2025, "性别不能为空");
        }
        if (inheritor.getAge() == null || inheritor.getAge() < 18 || inheritor.getAge() > 100) {
            return Result.error(2025, "年龄必须在18-100岁之间");
        }
        if (inheritor.getRegion() == null || inheritor.getRegion().trim().isEmpty()) {
            return Result.error(2025, "地区不能为空");
        }
        if (inheritor.getHeritageItem() == null || inheritor.getHeritageItem().trim().isEmpty()) {
            return Result.error(2025, "非遗项目不能为空");
        }
        if (inheritor.getTitle() == null || inheritor.getTitle().trim().isEmpty()) {
            return Result.error(2025, "称号不能为空");
        }

        // 设置ID和更新时间
        inheritor.setId(id);
        inheritor.setUpdateTime(LocalDateTime.now());
        // 保持原有的创建时间
        inheritor.setCreateTime(existingInheritor.getCreateTime());

        boolean success = inheritorService.updateById(inheritor);
        return success ? Result.success("更新成功") : Result.error(500, "更新失败");
    }

    // 删除传承人
    @DeleteMapping("/inheritors/{id}")
    public Result<?> deleteInheritor(@PathVariable Long id) {
        Inheritor inheritor = inheritorService.getById(id);
        if (inheritor == null) {
            return Result.error(404, "传承人不存在");
        }

        boolean success = inheritorService.removeById(id);
        return success ? Result.success("删除成功") : Result.error(500, "删除失败");
    }
}
