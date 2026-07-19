package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.param.MedicalPolicyParam;
import cn.exam.MedicalTreatmentbackend.service.MedicalPolicyService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;

/**
 * 医保政策控制器
 * 处理医保政策的CRUD操作，包括分页查询、添加、更新和删除
 */
@Api(tags = "医保政策管理")
@RestController
@RequestMapping("/api/medical_policys")
@CrossOrigin
public class MedicalPolicyController {

    @Autowired
    private MedicalPolicyService medicalPolicyService;

    /**
     * 分页查询医保政策列表
     *
     * @param param 包含分页参数和查询条件的参数对象
     * @return 包含政策列表和分页信息的响应
     */
    @ApiOperation(value = "分页查询医保政策", notes = "支持分页和条件筛选")
    @GetMapping
    public Msg getMedicalPolicyWithPage(MedicalPolicyParam param) {
        return medicalPolicyService.getMedicalPolicyWithPage(param);
    }

    /**
     * 添加新的医保政策
     *
     * @param param 包含政策信息的参数对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "添加医保政策", notes = "仅管理员角色可操作")
    @RolesAllowed({"1"})
    @PostMapping
    public Msg saveMedicalPolicy(@RequestBody MedicalPolicyParam param) {
        return medicalPolicyService.saveMedicalPolicy(param);
    }

    /**
     * 更新医保政策信息
     *
     * @param id    政策ID
     * @param param 包含更新信息的参数对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "更新医保政策", notes = "仅管理员角色可操作，标题、内容和城市不能为空")
    @RolesAllowed({"1"})
    @PutMapping("/{id}")
    public Msg updateMedicalPolicy(@PathVariable Long id, @RequestBody MedicalPolicyParam param) {
        // 参数校验
        if (!StringUtils.hasLength(param.getTitle())) {
            return Msg.fail().mess("标题不能为空");
        }
        if (!StringUtils.hasLength(param.getMessage())) {
            return Msg.fail().mess("内容不能为空");
        }
        if (param.getCityId() == null) {
            return Msg.fail().mess("城市不能为空");
        }
        return medicalPolicyService.updateMedicalPolicy(id, param);
    }

    /**
     * 根据ID删除医保政策
     *
     * @param id 政策ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "删除医保政策", notes = "仅管理员角色可操作")
    @RolesAllowed({"1"})
    @DeleteMapping("/{id}")
    public Msg deleteMedicalPolicy(@PathVariable Long id) {
        return medicalPolicyService.deleteMedicalPolicy(id);
    }
}
