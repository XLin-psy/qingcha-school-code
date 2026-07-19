package cn.exam.MedicalTreatmentbackend.controller;
import cn.exam.MedicalTreatmentbackend.param.MaterialParam;
import cn.exam.MedicalTreatmentbackend.service.MaterialService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;

/**
 * 必备材料控制器
 * 处理材料相关的CRUD操作
 */
@Api(tags = "必备材料管理")
@RestController
@RequestMapping("/api/materials")
@CrossOrigin
public class MaterialController {

    @Autowired
    private MaterialService materialService;

    /**
     * 分页查询必备材料列表
     * @param param 包含分页信息和查询条件的参数对象
     * @return 包含材料列表和分页信息的响应
     */
    @ApiOperation(value = "分页查询必备材料", notes = "支持关键字搜索和分页查询")
    @GetMapping
    public Msg getMaterialsWithPage(MaterialParam param) {
        return materialService.getAllMaterialWithPage(param);
    }

    /**
     * 添加新的必备材料
     * @param param 材料信息参数
     * @return 操作结果响应
     */
    @ApiOperation(value = "添加必备材料", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @PostMapping
    public Msg saveMaterial(@RequestBody MaterialParam param) {
        // 参数校验
        if (!StringUtils.hasLength(param.getTitle())) {
            return Msg.fail().mess("标题不能为空");
        }
        if (!StringUtils.hasLength(param.getMessage())) {
            return Msg.fail().mess("内容不能为空");
        }
        return materialService.saveMaterial(param);
    }

    /**
     * 更新必备材料信息
     * @param id 材料ID
     * @param param 包含更新信息的参数对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "更新必备材料", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @PutMapping("/{id}")
    public Msg updateMaterial(@PathVariable Integer id, @RequestBody MaterialParam param) {
        // 参数校验
        if (!StringUtils.hasLength(param.getTitle())) {
            return Msg.fail().mess("标题不能为空");
        }
        if (!StringUtils.hasLength(param.getMessage())) {
            return Msg.fail().mess("内容不能为空");
        }
        return materialService.updateMaterial(id, param);
    }

    /**
     * 根据ID删除必备材料
     * @param id 材料ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "删除必备材料", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @DeleteMapping("/{id}")
    public Msg deleteMaterial(@PathVariable Long id) {
        return materialService.deleteMaterial(id);
    }
}
