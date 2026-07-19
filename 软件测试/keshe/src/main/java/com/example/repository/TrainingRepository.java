package com.example.repository;

import com.example.model.Training;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TrainingRepository extends JpaRepository<Training, Long> {
    @Query("SELECT t FROM Training t WHERE t.name LIKE %:keyword% OR t.trainer LIKE %:keyword%")
    List<Training> searchByKeyword(@Param("keyword") String keyword);
}