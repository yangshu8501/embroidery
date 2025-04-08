package com.heritage.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.common.Result;
import com.heritage.entity.HeritageItem;
import com.heritage.entity.User;
import com.heritage.service.HeritageItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理端接口
 * 非遗项目
 */
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminHeritageController {

    @Autowired
    private HeritageItemService heritageItemService;

    // 非遗项目列表
    @GetMapping("/heritage")
    public Result<Map<String, Object>> getHeritageList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "1") Long userId) {
        IPage<HeritageItem> pageResult = heritageItemService.newSearchItems(keyword, category, region, sort, page, 12,userId);
        List<String> categories = Arrays.asList("传统技艺", "传统美术", "传统音乐", "传统舞蹈", "传统戏剧", "传统体育");
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");
        Map<String, Object> data = new HashMap<>();
        data.put("items", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("categories", categories);
        data.put("regions", regions);

        return Result.success(data);
    }

    // 非遗项目详情
    @GetMapping("/heritage/{id}")
    public Result<HeritageItem> getHeritageDetail(@PathVariable Long id) {
        HeritageItem item = heritageItemService.getById(id);
        if (item == null) {
            return Result.error(404, "非遗项目不存在");
        }
        return Result.success(item);
    }

    // 添加非遗项目
    @PostMapping("/heritage/add")
    public Result<?> addHeritage(@RequestBody HeritageItem item) {
        // 参数校验
        if (item.getName() == null || item.getName().trim().isEmpty()) {
            return Result.error(2025, "项目名称不能为空");
        }
        if (item.getDescription() == null || item.getDescription().trim().isEmpty()) {
            return Result.error(2025, "项目描述不能为空");
        }
        if (item.getCategory() == null || item.getCategory().trim().isEmpty()) {
            return Result.error(2025, "项目类别不能为空");
        }
        if (item.getRegion() == null || item.getRegion().trim().isEmpty()) {
            return Result.error(2025, "所属地区不能为空");
        }

        // 设置默认值
        item.setViewCount(0);
        item.setFavoriteCount(0);
        item.setCreateTime(LocalDateTime.now());
        item.setUpdateTime(LocalDateTime.now());
        
        boolean success = heritageItemService.save(item);
        return success ? Result.success("添加成功") : Result.error(500, "添加失败");
    }

    // 更新非遗项目
    @PutMapping("/heritage/{id}")
    public Result<?> updateHeritage(@PathVariable Long id, @RequestBody HeritageItem item) {
        // 检查是否存在
        HeritageItem existingItem = heritageItemService.getById(id);
        if (existingItem == null) {
            return Result.error(404, "非遗项目不存在");
        }

        // 参数校验
        if (item.getName() == null || item.getName().trim().isEmpty()) {
            return Result.error(2025, "项目名称不能为空");
        }
        if (item.getDescription() == null || item.getDescription().trim().isEmpty()) {
            return Result.error(2025, "项目描述不能为空");
        }
        if (item.getCategory() == null || item.getCategory().trim().isEmpty()) {
            return Result.error(2025, "项目类别不能为空");
        }
        if (item.getRegion() == null || item.getRegion().trim().isEmpty()) {
            return Result.error(2025, "所属地区不能为空");
        }

        // 设置ID和更新时间
        item.setId(id);
        item.setUpdateTime(LocalDateTime.now());
        // 保持原有的创建时间
        item.setCreateTime(existingItem.getCreateTime());
        // 保持原有的浏览量和收藏数
        item.setViewCount(existingItem.getViewCount());
        item.setFavoriteCount(existingItem.getFavoriteCount());

        boolean success = heritageItemService.updateById(item);
        return success ? Result.success("更新成功") : Result.error(500, "更新失败");
    }

    // 删除非遗项目
    @DeleteMapping("/heritage/{id}")
    public Result<?> deleteHeritage(@PathVariable Long id) {
        HeritageItem item = heritageItemService.getById(id);
        if (item == null) {
            return Result.error(404, "非遗项目不存在");
        }

        boolean success = heritageItemService.removeById(id);
        return success ? Result.success("删除成功") : Result.error(500, "删除失败");
    }
}
