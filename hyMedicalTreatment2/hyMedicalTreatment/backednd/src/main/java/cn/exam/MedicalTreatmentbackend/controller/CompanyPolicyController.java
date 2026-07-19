package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.param.CompanyPolicyParam;
import cn.exam.MedicalTreatmentbackend.service.CompanyPolicyService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;

/**
 * 医药公司政策控制器
 * 处理医药公司政策的CRUD操作，包括分页查询、添加、更新和删除
 */
@Api(tags = "医药公司政策管理")
@RestController
@RequestMapping("/api/company_policys")
@CrossOrigin
public class CompanyPolicyController {

    @Autowired
    private CompanyPolicyService companyPolicyService;

    /**
     * 分页查询医药公司政策列表
     *
     * @param param 包含分页参数和查询条件的参数对象
     * @return 包含政策列表和分页信息的响应
     */
    @ApiOperation(value = "分页查询医药公司政策", notes = "支持分页和关键字搜索")
    @GetMapping
    public Msg getPolicyWithPage(CompanyPolicyParam param) {
        return companyPolicyService.getAllPolicyWithPage(param);
    }

    /**
     * 添加新的医药公司政策
     *
     * @param param 包含政策信息的参数对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "添加医药公司政策", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @PostMapping
    public Msg saveMedicalPolicy(@RequestBody CompanyPolicyParam param) {
        return companyPolicyService.savePolicy(param);
    }

    /**
     * 更新医药公司政策信息
     *
     * @param id    政策ID
     * @param param 包含更新信息的参数对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "更新医药公司政策", notes = "管理员权限才能操作，标题、内容和公司ID不能为空")
    @RolesAllowed({"1"})
    @PutMapping("/{id}")
    public Msg updateMedicalPolicy(@PathVariable Long id, @RequestBody CompanyPolicyParam param) {
        // 参数校验
        if (!StringUtils.hasLength(param.getTitle())) {
            return Msg.fail().mess("标题不能为空");
        }
        if (!StringUtils.hasLength(param.getMessage())) {
            return Msg.fail().mess("内容不能为空");
        }
        if (param.getCompanyId() == null) {
            return Msg.fail().mess("公司ID不能为空");
        }
        return companyPolicyService.updatePolicy(id, param);
    }

    /**
     * 根据ID删除医药公司政策
     *
     * @param id 政策ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "删除医药公司政策", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @DeleteMapping("/{id}")
    public Msg deletePolicy(@PathVariable Long id) {
        return companyPolicyService.deletePolicy(id);
    }
}
