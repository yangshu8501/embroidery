package com.heritage.controller.admin;

import com.heritage.common.Result;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/admin")
@CrossOrigin // 允许跨域
public class UploadController {

    // 文件上传的基本路径
    private static final String UPLOAD_DIR = "D://upload";

    // 允许的图片文件类型
    private static final String[] ALLOWED_IMAGE_EXTENSIONS = {".jpg", ".jpeg", ".png", ".gif", ".bmp"};

    // 允许的视频文件类型
    private static final String[] ALLOWED_VIDEO_EXTENSIONS = {".mp4", ".avi", ".mov", ".wmv", ".flv", ".mkv"};

    // 最大图片文件大小 (10MB)
    private static final long MAX_IMAGE_FILE_SIZE = 10 * 1024 * 1024;

    // 最大视频文件大小 (500MB)
    private static final long MAX_VIDEO_FILE_SIZE = 500 * 1024 * 1024;

    /**
     * 处理图片上传
     * @param file 上传的文件
     * @return 上传结果
     */
    @PostMapping("/upload/image")
    public Result<?> uploadImage(@RequestParam("file") MultipartFile file) {
        // 检查文件是否为空
        if (file.isEmpty()) {
            return Result.error(400, "请选择文件上传");
        }

        // 获取原始文件名
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.trim().isEmpty()) {
            return Result.error(400, "文件名无效");
        }

        // 检查文件大小
        if (file.getSize() > MAX_IMAGE_FILE_SIZE) {
            return Result.error(400, "文件大小不能超过10MB");
        }

        // 检查文件类型
        String fileExtension = getFileExtension(originalFilename);
        if (!isAllowedExtension(fileExtension, ALLOWED_IMAGE_EXTENSIONS)) {
            return Result.error(400, "只允许上传图片文件(JPG, JPEG, PNG, GIF, BMP)");
        }

        return uploadFile(file, "images");
    }

    /**
     * 处理视频上传
     * @param file 上传的文件
     * @return 上传结果
     */
    @PostMapping("/upload/video")
    public Result<?> uploadVideo(@RequestParam("file") MultipartFile file) {
        // 检查文件是否为空
        if (file.isEmpty()) {
            return Result.error(400, "请选择文件上传");
        }

        // 获取原始文件名
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.trim().isEmpty()) {
            return Result.error(400, "文件名无效");
        }

        // 检查文件大小
        if (file.getSize() > MAX_VIDEO_FILE_SIZE) {
            return Result.error(400, "文件大小不能超过500MB");
        }

        // 检查文件类型
        String fileExtension = getFileExtension(originalFilename);
        if (!isAllowedExtension(fileExtension, ALLOWED_VIDEO_EXTENSIONS)) {
            return Result.error(400, "只允许上传视频文件(MP4, AVI, MOV, WMV, FLV, MKV)");
        }

        return uploadFile(file, "videos");
    }

    /**
     * 通用文件上传接口（兼容Element UI上传组件）
     * @param file 上传的文件
     * @return 上传结果
     */
    @PostMapping("/upload")
    public Result<?> uploadFile(@RequestParam("file") MultipartFile file) {
        System.out.println("接收到上传请求：" + file.getOriginalFilename());
        
        // 检查文件是否为空
        if (file.isEmpty()) {
            return Result.error(400, "请选择文件上传");
        }

        // 获取原始文件名
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.trim().isEmpty()) {
            return Result.error(400, "文件名无效");
        }

        // 检查文件类型
        String fileExtension = getFileExtension(originalFilename);

        // 根据文件扩展名判断是图片还是视频
        if (isAllowedExtension(fileExtension, ALLOWED_IMAGE_EXTENSIONS)) {
            // 检查图片文件大小
            if (file.getSize() > MAX_IMAGE_FILE_SIZE) {
                return Result.error(400, "图片文件大小不能超过10MB");
            }
            return uploadFile(file, "images");
        } else if (isAllowedExtension(fileExtension, ALLOWED_VIDEO_EXTENSIONS)) {
            // 检查视频文件大小
            if (file.getSize() > MAX_VIDEO_FILE_SIZE) {
                return Result.error(400, "视频文件大小不能超过500MB");
            }
            return uploadFile(file, "videos");
        } else {
            return Result.error(400, "只允许上传图片或视频文件");
        }
    }

    /**
     * 通用文件上传处理
     * @param file 上传的文件
     * @param fileType 文件类型（images/videos）
     * @return 上传结果
     */
    private Result<?> uploadFile(MultipartFile file, String fileType) {
        try {
            // 获取原始文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = getFileExtension(originalFilename);

            // 创建上传目录（如果不存在）
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                if (!uploadDir.mkdirs()) {
                    return Result.error(500, "创建上传目录失败");
                }
            }

            // 创建文件类型目录（images/videos）
            File typeDir = new File(uploadDir, fileType);
            if (!typeDir.exists()) {
                if (!typeDir.mkdirs()) {
                    return Result.error(500, "创建文件类型目录失败");
                }
            }

            // 按日期分类
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String dateDir = dateFormat.format(new Date());
            File dateDirFile = new File(typeDir, dateDir);
            if (!dateDirFile.exists()) {
                if (!dateDirFile.mkdirs()) {
                    return Result.error(500, "创建日期目录失败");
                }
            }

            // 生成新的文件名
            String newFilename = UUID.randomUUID().toString().replace("-", "") + fileExtension;

            // 创建完整的文件路径
            File destFile = new File(dateDirFile, newFilename);

            // 保存文件
            file.transferTo(destFile);

            // 生成访问URL (完整路径)
            String url = "http://localhost:8080/upload/" + fileType + "/" + dateDir + "/" + newFilename;
            
            // 日志输出
            System.out.println("文件保存成功: " + destFile.getAbsolutePath());
            System.out.println("访问路径: " + url);

            // 返回结果 (Element UI需要的格式)
            Map<String, Object> data = new HashMap<>();
            data.put("url", url);
            
            return Result.success(data);

        } catch (IOException e) {
            e.printStackTrace();
            return Result.error(500, "文件上传失败: " + e.getMessage());
        }
    }

    /**
     * 获取文件扩展名
     * @param filename 文件名
     * @return 扩展名（包含点，如 ".jpg"）
     */
    private String getFileExtension(String filename) {
        int dotIndex = filename.lastIndexOf('.');
        if (dotIndex < 0 || dotIndex == filename.length() - 1) {
            return "";
        }
        return filename.substring(dotIndex).toLowerCase();
    }

    /**
     * 检查文件扩展名是否在允许列表中
     * @param extension 扩展名
     * @param allowedExtensions 允许的扩展名列表
     * @return 是否允许
     */
    private boolean isAllowedExtension(String extension, String[] allowedExtensions) {
        if (extension == null || extension.isEmpty()) {
            return false;
        }

        for (String allowed : allowedExtensions) {
            if (allowed.equalsIgnoreCase(extension)) {
                return true;
            }
        }

        return false;
    }
} 