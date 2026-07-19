package com.example.controller;

import com.example.dto.TrainingDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.example.model.Training;
import com.example.repository.TrainingRepository;
import com.example.service.TrainingService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * TrainingService的单元测试类
 * 使用Mockito模拟Repository层，专注测试Service业务逻辑
 */
@SpringBootTest
public class TrainingServiceTest {

    @MockBean
    private TrainingRepository trainingRepository; // 模拟数据访问层

    @Autowired
    private TrainingService trainingService; // 待测试的服务层组件

    /**
     * 测试获取所有培训记录的功能
     * 验证：
     * 1. 返回的列表大小是否符合预期
     * 2. 验证Repository方法被正确调用
     */
    @Test
    public void testGetAllTrainings() {
        // 准备模拟数据
        List<Training> mockTrainings = Arrays.asList(
                new Training(),
                new Training()
        );

        // 当调用repository的findAll()方法时，返回模拟数据
        when(trainingRepository.findAll()).thenReturn(mockTrainings);

        // 执行测试方法
        List<Training> result = trainingService.getAllTrainings();

        // 断言 - 验证返回结果大小
        assertEquals(2, result.size(), "返回的培训记录数量应为2"); // 断言1

        // 验证 - 确保repository方法被调用一次
        verify(trainingRepository, times(1)).findAll(); // 验证1
    }

    /**
     * 测试创建培训记录的功能
     * 验证：
     * 1. 创建成功后返回对象不为空
     * 2. 返回对象的属性与输入一致
     * 3. 验证Repository的save方法被正确调用
     */
    @Test
    public void testCreateTraining() {
        // 创建有效的DTO对象
        TrainingDTO trainingDTO = new TrainingDTO();
        trainingDTO.setName("Python开发");

        // 模拟转换后的实体对象
        Training training = new Training();
        training.setName(trainingDTO.getName());

        // 当调用repository的save方法时，返回模拟实体
        when(trainingRepository.save(any(Training.class))).thenReturn(training);

        // 执行测试方法
        Training createdTraining = trainingService.createTraining(trainingDTO);

        // 断言 - 验证返回对象不为空
        assertNotNull(createdTraining, "创建的培训记录不应为空"); // 断言2

        // 断言 - 验证返回对象的属性
        assertEquals("Python开发", createdTraining.getName(), "培训名称应与输入一致"); // 断言3

        // 验证 - 确保repository的save方法被调用一次
        verify(trainingRepository, times(1)).save(any(Training.class)); // 验证2
    }
}