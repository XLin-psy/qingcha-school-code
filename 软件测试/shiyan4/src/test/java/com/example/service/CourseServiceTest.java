package com.example.service;

import com.example.model.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CourseServiceTest {
    private CourseService courseService;

    @BeforeEach
    void setUp() {
        courseService = new CourseService();
    }

    @Test
    void testAddCourse() {
        Course course = courseService.addCourse("Math", "Mathematics course");
        assertNotNull(course);
        assertEquals(1, course.getId());
    }

    @Test
    void testGetAllCourses() {
        courseService.addCourse("Math", "Mathematics course");
        courseService.addCourse("Physics", "Physics course");
        List<Course> courses = courseService.getAllCourses();
        assertEquals(2, courses.size());
    }

    @Test
    void testDeleteCourse() {
        courseService.addCourse("Math", "Mathematics course");
        assertTrue(courseService.deleteCourse(1));
        assertFalse(courseService.deleteCourse(999));
    }

    @Test
    void testUpdateCourse() {
        courseService.addCourse("Math", "Mathematics course");
        Course updated = courseService.updateCourse(1, "Advanced Math", "Advanced Mathematics");
        assertNotNull(updated);
        assertEquals("Advanced Math", updated.getName());
    }
}