package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.model.CityModel;
import cn.exam.MedicalTreatmentbackend.service.CityService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;

/**
 * 城市信息控制器
 * 处理城市信息的查询、添加和删除操作
 */
@Api(tags = "城市信息管理")
@RestController
@RequestMapping("/api/citys")
@CrossOrigin
public class CityController {
    @Autowired
    private CityService cityService;

    /**
     * 分页查询城市列表
     *
     * @param pn   当前页码，可选
     * @param size 每页显示数量，可选
     * @param name 查询关键字，可选
     * @return 包含城市列表和分页信息的响应
     */
    @ApiOperation(value = "分页查询城市", notes = "支持分页和关键字搜索")
    @GetMapping({"/{pn}/{size}", ""})
    public Msg getCityWithPage(@PathVariable(value = "pn", required = false) Integer pn,
                               @PathVariable(value = "size", required = false) Integer size,
                               @RequestParam(required = false) String name) {
        PageInfo<CityModel> info = cityService.getCityWithPage(pn, size, name);
        return info != null ? Msg.success().data("cityPageInfo", info) : Msg.fail();
    }

    /**
     * 根据ID查询单个城市信息
     *
     * @param id 城市ID
     * @return 包含城市信息的响应
     */
    @ApiOperation(value = "根据ID查询城市", notes = "获取指定ID的城市详细信息")
    @GetMapping("{id}")
    public Msg getCityById(@PathVariable Integer id) {
        return cityService.getCityById(id);
    }

    /**
     * 新增城市信息
     *
     * @param cityNumber 城市编号
     * @return 操作结果响应
     */
    @ApiOperation(value = "新增城市", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @PostMapping
    public Msg saveCity(Integer cityNumber) {
        // 检查城市是否已存在
        if (cityService.checkCityByName(cityNumber) > 0) {
            return Msg.fail().mess("城市已经存在").code(10004);
        }
        return cityService.saveCity(cityNumber);
    }

    /**
     * 根据ID删除城市信息
     *
     * @param id 城市ID
     * @return 操作结果响应
     */
    @ApiOperation(value = "删除城市", notes = "管理员权限才能操作")
    @RolesAllowed({"1"})
    @DeleteMapping("{id}")
    public Msg deleteCityById(@PathVariable Integer id) {
        return cityService.deleteCityById(id);
    }
}
