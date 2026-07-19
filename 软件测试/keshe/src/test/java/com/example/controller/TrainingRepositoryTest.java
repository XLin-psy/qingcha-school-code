package com.example.controller;

import com.example.model.Training;
import com.example.repository.TrainingRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE) // 关键：禁用嵌入式数据库，使用配置的MySQL
public class TrainingRepositoryTest {

    @Autowired
    private TrainingRepository trainingRepository;

    @AfterEach
    void tearDown() {
        trainingRepository.deleteAll(); // 每次测试后清理数据库
    }

    @Test
    public void testSearchByKeyword() {
        // 初始化测试数据
        Training training1 = new Training();
        training1.setName("Java培训");
        training1.setTrainer("张三");
        training1.setDuration("30");
        Training training2 = new Training();
        training2.setName("Python培训");
        training2.setTrainer("李四");
        training2.setDuration("40");
        trainingRepository.saveAll(Arrays.asList(training1, training2));

        // 执行查询
        List<Training> result = trainingRepository.searchByKeyword("Java");

        // 验证结果
        assertEquals(1, result.size(), "应找到1条匹配记录");
        assertEquals("Java培训", result.get(0).getName(), "名称应匹配");
        assertEquals("张三", result.get(0).getTrainer(), "培训师应正确");
    }
}