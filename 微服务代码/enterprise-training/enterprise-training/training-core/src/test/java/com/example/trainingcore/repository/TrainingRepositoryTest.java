package com.example.trainingcore.repository;

import com.example.trainingcore.domain.TrainingCourse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TrainingRepositoryTest {

    @Autowired
    private TrainingRepository repository;

    @Test
    void testSaveAndFind() {
        TrainingCourse course = new TrainingCourse();
        course.setSkillName("测试课程");
        course.setContent("测试内容");
        course.setCreateTime(LocalDateTime.now());
        course.setStartTime(LocalDateTime.now().plusDays(1));
        course.setEndTime(LocalDateTime.now().plusDays(3));
        
        TrainingCourse saved = repository.save(course);
        assertNotNull(saved.getId());
        
        TrainingCourse found = repository.findById(saved.getId()).orElse(null);
        assertEquals("测试课程", found.getSkillName());
    }
}