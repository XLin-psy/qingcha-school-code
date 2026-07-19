package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.service.DashboardService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.security.RolesAllowed;

/**
 * 数据面板控制器
 * 提供系统各类数据统计和展示功能
 */
@Api(tags = "数据面板管理")
@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
public class DashboardController {
    @Autowired
    private DashboardService dashboardService;

    /**
     * 获取数据面板统计数据
     *
     * @return 包含各类统计数据的响应
     */
    @ApiOperation(value = "获取数据面板统计", notes = "管理员和医生角色可访问")
    @RolesAllowed({"1", "2"})
    @GetMapping
    public Msg getDashboardData() {
        ObjectNode node = dashboardService.getDashboardData();
        return Msg.success().data("data", node);
    }
}
