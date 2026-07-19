package com.j.controller;

import com.j.mapper.DrugMapper;
import com.j.mapper.OrderMapper;
import com.j.pojo.Checks;
import com.j.pojo.Drug;
import com.j.pojo.Orders;
import com.j.pojo.Patient;
import com.j.service.*;
import com.j.utils.JwtUtil;
import com.j.utils.PdfUtil;
import com.j.utils.ResponseData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import redis.clients.jedis.JedisPool;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("drug")
public class DrugController {
    @Autowired
    private DrugService drugService;
    /**
     * 分页模糊查询所有药物信息
     */
    @RequestMapping("findAllDrugs")
    public ResponseData findAllDrugs(int pageNumber, int size, String query){
        return ResponseData.success("返回所有药物信息成功", this.drugService.findAllDrugs(pageNumber, size, query));
    }
    /**
     * 根据id查找药物
     */
    @RequestMapping("findDrug")
    public ResponseData findDrug(int drId){
        return ResponseData.success("根据id查找药物成功", this.drugService.findDrug(drId));
    }
    /**
     * 增加药物信息
     */
    @RequestMapping("addDrug")
    @ResponseBody
    public ResponseData addDrug(Drug drug) {
        Boolean bo = this.drugService.addDrug(drug);
        if (bo) {
            return ResponseData.success("增加药物信息成功");
        }
        return ResponseData.fail("增加药物信息失败！账号或已被占用");
    }
    /**
     * 删除药物信息
     */
    @RequestMapping("deleteDrug")
    public ResponseData deleteDrug(@RequestParam(value = "drId") int drId) {
        Boolean bo = this.drugService.deleteDrug(drId);
        if (bo){
            return ResponseData.success("删除药物信息成功");
        }
        return ResponseData.fail("删除药物信息失败");
    }
    /**
     * 修改药物信息
     */
    @RequestMapping("modifyDrug")
    @ResponseBody
    public ResponseData modifyDrug(Drug drug) {
        this.drugService.modifyDrug(drug);
        return ResponseData.success("修改药物项目信息成功");
    }

}
