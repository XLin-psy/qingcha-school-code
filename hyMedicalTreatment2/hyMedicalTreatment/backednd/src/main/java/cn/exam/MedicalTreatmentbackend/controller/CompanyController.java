package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.domain.DrugCompany;
import cn.exam.MedicalTreatmentbackend.service.CompanyService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;

/**
 * 医药公司控制器
 * 处理医药公司信息的CRUD操作
 */
@Api(tags = "医药公司管理")
@RestController
@RequestMapping("/api/companys")
@CrossOrigin
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    /**
     * 分页查询医药公司列表
     *
     * @param pn   当前页码，可选
     * @param size 每页显示数量，可选
     * @param name 查询关键字，可选，不为空则进行模糊查询
     * @return 包含公司列表和分页信息的响应
     */
    @ApiOperation(value = "分页查询医药公司", notes = "支持分页和关键字模糊搜索")
    @GetMapping({"/{pn}/{size}", ""})
    public Msg getCompanyWithPage(@PathVariable(value = "pn", required = false) Integer pn,
                                  @PathVariable(value = "size", required = false) Integer size,
                                  @RequestParam(required = false) String name) {
        PageInfo<DrugCompany> info = companyService.getCompanyWithPage(pn, size, name);
        return info != null ? Msg.success().data("pageInfo", info) : Msg.fail();
    }

    /**
     * 根据ID查询单个医药公司信息
     *
     * @param id 公司ID
     * @return 包含公司信息的响应
     */
    @ApiOperation(value = "根据ID查询医药公司", notes = "获取指定ID的公司详细信息")
    @GetMapping("{id}")
    public Msg getCompanyById(@PathVariable Integer id) {
        return companyService.getCompanyById(id);
    }

    /**
     * 添加新的医药公司信息
     *
     * @param company 公司信息对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "添加医药公司", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @PostMapping
    public Msg saveCompany(@RequestBody DrugCompany company) {
        // 参数校验
        if (!StringUtils.hasLength(company.getCompanyName()) || !StringUtils.hasLength(company.getCompanyPhone())) {
            return Msg.fail().mess("公司名称和电话不能为空");
        }
        return companyService.saveCompany(company);
    }

    /**
     * 更新医药公司信息
     *
     * @param id      公司ID
     * @param company 包含更新信息的公司对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "更新医药公司", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @PutMapping("/{id}")
    public Msg updateCompanyById(@PathVariable Long id, @RequestBody DrugCompany company) {
        // 参数校验
        if (!StringUtils.hasLength(company.getCompanyName())) {
            return Msg.fail().mess("公司名称不能为空");
        }
        if (!StringUtils.hasLength(company.getCompanyPhone())) {
            return Msg.fail().mess("公司电话不能为空");
        }
        return companyService.updateCompanyById(id, company);
    }

    /**
     * 根据ID删除医药公司信息
     *
     * @param id 公司ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "删除医药公司", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @DeleteMapping("{id}")
    public Msg deleteCompanyById(@PathVariable Integer id) {
        return companyService.deleteCompanyById(id);
    }
}
