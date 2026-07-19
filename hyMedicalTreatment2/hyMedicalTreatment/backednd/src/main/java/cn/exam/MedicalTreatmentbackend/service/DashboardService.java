package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.domain.DrugCompany;
import cn.exam.MedicalTreatmentbackend.domain.Sale;
import cn.exam.MedicalTreatmentbackend.mapper.CompanyMapper;
import cn.exam.MedicalTreatmentbackend.mapper.DoctorMapper;
import cn.exam.MedicalTreatmentbackend.mapper.DrugMapper;
import cn.exam.MedicalTreatmentbackend.mapper.SaleMapper;
import cn.exam.MedicalTreatmentbackend.model.*;
import cn.exam.MedicalTreatmentbackend.param.DoctorParam;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

/**
 * 仪表盘服务类
 * 提供系统首页仪表盘所需的各类统计数据
 */
@Service
public class DashboardService {
    @Autowired
    private DoctorMapper doctorMapper;
    
    @Autowired
    private DrugMapper drugMapper;
    
    @Autowired
    private CompanyMapper companyMapper;
    
    @Autowired
    private SaleMapper saleMapper;
    
    @Autowired
    private MaterialService materialService;
    
    @Autowired
    private CompanyPolicyService companyPolicyService;

    /**
     * 获取仪表盘所需的各类统计数据
     * 
     * @return 包含医生级别统计、诊治类型统计、必备材料和政策信息的ObjectNode
     */
    public ObjectNode getDashboardData() {
        // 1. 获取医生相关统计数据
        List<DoctorModel> doctorList = doctorMapper.getAllDoctor(new DoctorParam());
        
        // 统计不同级别的医生数量
        int level1Count = 0, level2Count = 0, level3Count = 0;
        
        // 获取所有诊治类型并初始化统计Map
        List<TreatTypeModel> treatTypeList = doctorMapper.getAllTreatType();
        HashMap<String, Integer> treatTypeCountMap = new HashMap<>();
        for (TreatTypeModel treatType : treatTypeList) {
            treatTypeCountMap.put(treatType.getName(), 0);
        }
        
        // 统计各级别医生数量和各诊治类型医生数量
        for (DoctorModel doctor : doctorList) {
            // 统计医生级别
            if (doctor.getLevelId() == 1) {
                level1Count++;
            } else if (doctor.getLevelId() == 2) {
                level2Count++;
            } else if (doctor.getLevelId() == 3) {
                level3Count++;
            }
            
            // 统计诊治类型
            if (treatTypeCountMap.containsKey(doctor.getTreatType())) {
                treatTypeCountMap.put(doctor.getTreatType(), 
                                      treatTypeCountMap.get(doctor.getTreatType()) + 1);
            }
        }
        
        // 2. 获取必备材料和政策信息
        List<MaterialModel> materialList = materialService.getFirstMaterialWithPage();
        List<CompanyPolicyModel> policyList = companyPolicyService.getFirstPolicyWithPage();
        
        // 3. 构建返回数据
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode resultNode = objectMapper.createObjectNode();
        
        // 封装医生级别统计数据
        ObjectNode docLevelNode = objectMapper.createObjectNode();
        docLevelNode.put("l1", level1Count);
        docLevelNode.put("l2", level2Count);
        docLevelNode.put("l3", level3Count);
        resultNode.put("docLevel", docLevelNode);
        
        // 封装诊治类型统计数据
        JsonNode treatTypeNode = objectMapper.convertValue(treatTypeCountMap, JsonNode.class);
        resultNode.put("treatMap", treatTypeNode);
        
        // 封装必备材料数据
        JsonNode materialNode = objectMapper.valueToTree(materialList);
        resultNode.put("materials", materialNode);
        
        // 封装政策信息数据
        JsonNode policyNode = objectMapper.valueToTree(policyList);
        resultNode.put("policys", policyNode);
        
        return resultNode;
    }
}
