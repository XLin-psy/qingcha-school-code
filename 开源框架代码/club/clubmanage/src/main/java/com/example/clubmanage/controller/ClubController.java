package com.example.clubmanage.controller;

import com.example.clubmanage.entity.Club;
import com.example.clubmanage.service.ClubService;
import com.example.clubmanage.util.FileUploadUtil;
import com.example.clubmanage.util.PageResult;
import com.example.clubmanage.util.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {
    private static final Logger logger = LoggerFactory.getLogger(ClubController.class);

    @Autowired
    private ClubService clubService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    // 获取所有社团
    @GetMapping("/list")
    public Result<List<Club>> getClubList() {
        return Result.success(clubService.findAllClubs());
    }

    // 按风格统计社团数量
    @GetMapping("/countByStyle")
    public Result<List<Map<String, Object>>> getClubCountByStyle() {
        return Result.success(clubService.getClubCountByStyle());
    }

    // 分页查询
    @GetMapping("/page")
    public Result<PageResult<Club>> getClubsByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String search) {
        List<Club> clubs = clubService.findClubsByPage(pageNum, pageSize, search);
        int total = clubService.getTotalCount(search);
        PageResult<Club> pageResult = new PageResult<>(clubs, total, pageNum, pageSize);
        return Result.success(pageResult);
    }

    // 根据ID查询社团
    @GetMapping("/{id}")
    public Result<Club> getClubById(@PathVariable Integer id) {
        Club club = clubService.findClubById(id);
        if (club != null) {
            return Result.success(club);
        } else {
            return Result.error("社团不存在");
        }
    }

    // 新增社团
    @PostMapping
    public Result<String> addClub(@RequestBody Club club) {
        int result = clubService.addClub(club);
        if (result > 0) {
            return Result.success("添加成功");
        } else {
            return Result.error("添加失败");
        }
    }

    // 更新社团
    @PutMapping
    public Result<String> updateClub(@RequestBody Club club) {
        if (club == null) {
            logger.error("更新社团时传入的 Club 对象为空");
            return Result.error("更新失败，传入的社团信息为空");
        }
        if (club.getId() == null) {
            logger.error("更新社团时传入的 Club 对象 ID 为空，接收到的Club对象信息为：{}", club);
            return Result.error("更新失败，传入的社团 ID 为空");
        }
        try {
            int result = clubService.updateClub(club); // 正确接收 int 类型的返回值
            if (result > 0) {
                return Result.success("更新成功");
            } else {
                return Result.error("更新失败");
            }
        } catch (Exception e) {
            logger.error("更新社团信息时发生异常", e);
            return Result.error("更新失败，发生异常: " + e.getMessage());
        }
    }

    // 删除社团
    @DeleteMapping("/{id}")
    public Result<String> deleteClub(@PathVariable Integer id) {
        int result = clubService.deleteClub(id);
        if (result > 0) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    // 批量删除
    @DeleteMapping("/batch")
    public Result<String> batchDeleteClubs(@RequestBody List<Integer> ids) {
        int result = clubService.batchDeleteClubs(ids);
        if (result > 0) {
            return Result.success("批量删除成功");
        } else {
            return Result.error("批量删除失败");
        }
    }

    // 模糊查询
    @GetMapping("/search")
    public Result<List<Club>> searchClubs(@RequestParam String keyword) {
        return Result.success(clubService.searchClubs(keyword));
    }

    // 上传社团logo
    @PostMapping("/upload")
    public Result<String> uploadLogo(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("请选择要上传的文件");
        }

        try {
            String fileName = FileUploadUtil.saveFile(uploadDir, file);
            return Result.success(fileName);
        } catch (IOException e) {
            e.printStackTrace();
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }
}    