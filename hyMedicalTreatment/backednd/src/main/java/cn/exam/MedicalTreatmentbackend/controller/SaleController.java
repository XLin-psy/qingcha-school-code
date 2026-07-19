package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.domain.Sale;
import cn.exam.MedicalTreatmentbackend.service.SaleService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;

/**
 * 药店控制器
 * 处理药店信息的CRUD操作，包括分页查询、添加、更新和删除
 */
@Api(tags = "药店管理")
@RestController
@RequestMapping("/api/sales")
//@CrossOrigin
public class SaleController {

    @Autowired
    private SaleService saleService;

    /**
     * 分页查询药店列表
     * 
     * @param pn   当前页码，可选，不提供则查询所有
     * @param size 每页显示数量，可选
     * @param name 查询关键字，可选，不为空则进行模糊查询
     * @return 包含药店列表和分页信息的响应
     */
    @ApiOperation(value = "分页查询药店", notes = "支持分页和关键字模糊搜索，不提供分页参数则查询所有药店")
    @GetMapping({"/{pn}/{size}",""})
    public Msg getSaleWithPage(@PathVariable(value = "pn",required = false) Integer pn,
                               @PathVariable(value = "size",required = false) Integer size,
                               @RequestParam(required = false) String name) {
        PageInfo<Sale> info = saleService.getSaleWithPage(pn, size, name);
        return info != null ? Msg.success().data("salePageInfo", info) : Msg.fail();
    }

    /**
     * 根据ID查询单个药店信息
     * 
     * @param id 药店ID
     * @return 包含药店信息的响应
     */
    @ApiOperation(value = "根据ID查询药店", notes = "获取指定ID的药店详细信息")
    @GetMapping("{id}")
    public Msg getSaleById(@PathVariable Integer id) {
        return saleService.getSaleById(id);
    }

    /**
     * 添加新的药店信息
     * 
     * @param sale 药店信息对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "添加药店", notes = "仅管理员角色可操作，药店名称和电话为必填项")
    @RolesAllowed({"1"})
    @PostMapping
    public Msg saveSale(@RequestBody Sale sale) {
        // 参数校验
        if (!StringUtils.hasLength(sale.getSaleName()) || !StringUtils.hasLength(sale.getSalePhone())) {
            return Msg.fail().mess("药店名称和电话不能为空");
        }
        return saleService.saveSale(sale);
    }

    /**
     * 根据ID删除药店
     * 
     * @param id 药店ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "删除药店", notes = "仅管理员角色可操作")
    @RolesAllowed({"1"})
    @DeleteMapping("{id}")
    public Msg deleteSaleById(@PathVariable Integer id) {
        return saleService.deleteSaleById(id);
    }

    /**
     * 更新药店信息
     * 
     * @param id   药店ID
     * @param sale 包含更新信息的药店对象
     * @return 操作结果响应
     */
    @ApiOperation(value = "更新药店", notes = "仅管理员角色可操作，药店名称和电话为必填项")
    @RolesAllowed({"1"})
    @PutMapping("/{id}")
    public Msg updateSaleById(@PathVariable Long id, @RequestBody Sale sale) {
        // 参数校验
        if (!StringUtils.hasLength(sale.getSaleName())) {
            return Msg.fail().mess("药店名称不能为空");
        }
        if (!StringUtils.hasLength(sale.getSalePhone())) {
            return Msg.fail().mess("药店电话不能为空");
        }
        return saleService.updateSaleById(id, sale);
    }
}