package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.model.DrugModel;
import cn.exam.MedicalTreatmentbackend.param.DrugParam;
import cn.exam.MedicalTreatmentbackend.service.DrugService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;
import java.util.Date;

/**
 * 药品控制器
 * 处理药品信息的CRUD操作，包括分页查询、添加、更新和删除
 */
@Api(tags = "药品管理")
@RestController
@RequestMapping("/api/drugs")
@CrossOrigin
public class DrugController {

    @Autowired
    private DrugService drugService;

    /**
     * 分页查询药品列表
     *
     * @param pn   当前页码
     * @param size 每页显示数量
     * @param name 查询关键字，不为空则进行模糊查询
     * @return 包含药品列表和分页信息的响应
     */
    @ApiOperation(value = "分页查询药品", notes = "支持分页和关键字模糊搜索")
    @GetMapping("/{pn}/{size}")
    public Msg getDrugWithPage(@PathVariable int pn, @PathVariable int size, @RequestParam(required = false) String name) {
        PageInfo<DrugModel> info = drugService.getDrugWithPage(pn, size, name);
        return info != null ? Msg.success().data("drugPageInfo", info) : Msg.fail();
    }

    /**
     * 添加新的药品信息
     *
     * @param drugParam 药品信息参数对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "添加药品", notes = "管理员和医生角色可操作")
    @RolesAllowed({"1", "2"})
    @PostMapping
    public Msg saveDrug(@RequestBody DrugParam drugParam) {
        // 设置创建和更新时间
        drugParam.setCreatetime(new Date());
        drugParam.setUpdatetime(new Date());
        return drugService.saveDrug(drugParam);
    }

    /**
     * 更新药品信息
     *
     * @param id        药品ID
     * @param drugParam 包含更新信息的药品参数对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "更新药品", notes = "仅管理员角色可操作")
    @RolesAllowed({"1"})
    @PutMapping("/{id}")
    public Msg updateDrug(@PathVariable Long id, @RequestBody DrugParam drugParam) {
        return drugService.updateDrug(id, drugParam);
    }

    /**
     * 根据ID删除药品信息及其与药店的关联信息
     *
     * @param drugId 药品ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "删除药品", notes = "仅管理员角色可操作")
    @RolesAllowed({"1"})
    @DeleteMapping("/{drugId}")
    public Msg deleteDrug(@PathVariable Long drugId) {
        return drugService.deleteDrug(drugId);
    }
}