package cn.exam.MedicalTreatmentbackend.controller;
import cn.exam.MedicalTreatmentbackend.param.DoctorParam;
import cn.exam.MedicalTreatmentbackend.service.DoctorService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;

/**
 * 医师控制器
 * 处理医师信息的CRUD操作，包括新增、查询、更新、删除和密码重置等功能
 */
@Api(tags = "医师管理")
@RestController
@RequestMapping("/api/doctors")
@CrossOrigin
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    /**
     * 新增医师信息
     * 
     * @param param 医师信息参数对象，包含姓名、性别、年龄等基本信息
     * @return 操作结果响应
     */
    @ApiOperation(value = "新增医师", notes = "管理员和医生角色可操作")
    @RolesAllowed({"1","2"})
    @PostMapping
    public Msg saveDoctor(@RequestBody @Validated DoctorParam param) {
        return doctorService.saveDoctor(param);
    }

    /**
     * 获取所有的医生级别信息和诊治类型信息
     * 
     * @return 包含医生级别和诊治类型信息的响应
     */
    @ApiOperation(value = "获取医生级别和诊治类型", notes = "管理员和医生角色可访问")
    @RolesAllowed({"1","2"})
    @GetMapping("/info")
    public Msg getLevelAndType() {
        return doctorService.getLevelAndType();
    }

    /**
     * 修改医师信息
     * 
     * @param id    医师ID
     * @param param 包含更新信息的医师参数对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "更新医师信息", notes = "仅管理员角色可操作")
    @RolesAllowed({"1"})
    @PutMapping("/{id}")
    public Msg updateDoctor(@PathVariable Long id, @RequestBody DoctorParam param) {
        return doctorService.updateDoctor(id, param);
    }

    /**
     * 根据ID删除医师信息及其账户
     * 
     * @param id 医师ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "删除医师", notes = "仅管理员角色可操作")
    @RolesAllowed({"1"})
    @DeleteMapping("{id}")
    public Msg deleteDoctor(@PathVariable Long id) {
        return doctorService.deleteDoctorById(id);
    }

    /**
     * 重置医师密码为默认值
     * 
     * @param id 医师ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "重置医师密码", notes = "仅管理员角色可操作")
    @RolesAllowed({"1"})
    @PutMapping("/reset/{id}")
    public Msg resetPwd(@PathVariable Long id) {
        return doctorService.resetPwd(id);
    }

    /**
     * 分页查询医师列表
     * 
     * @param param 包含分页参数和查询条件的参数对象
     * @return 包含医师列表和分页信息的响应
     */
    @ApiOperation(value = "分页查询医师", notes = "管理员和医生角色可访问，支持关键字搜索")
    @RolesAllowed({"1","2"})
    @GetMapping
    public Msg getDoctorWithPage(DoctorParam param) {
        return doctorService.getDoctorWithPage(param);
    }
}