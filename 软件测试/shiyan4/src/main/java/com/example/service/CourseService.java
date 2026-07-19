package com.example.service;

import com.example.model.Course;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private final List<Course> courses = new ArrayList<>();
    private int nextId = 1;

    public Course addCourse(String name, String description) {
        Course course = new Course(nextId++, name, description);
        courses.add(course);
        return course;
    }

    public boolean deleteCourse(int id) {
        return courses.removeIf(c -> c.getId() == id);
    }

    public Course updateCourse(int id, String name, String description) {
        return courses.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .map(c -> {
                    c.setName(name);
                    c.setDescription(description);
                    return c;
                })
                .orElse(null);
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public Course getCourseById(int id) {
        return courses.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}