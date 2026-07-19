package com.example.service;

import com.example.dto.TrainingDTO;
import com.example.model.Training;
import com.example.repository.TrainingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingService {
    @Autowired
    private TrainingRepository trainingRepository;

    public List<Training> getAllTrainings() {
        return trainingRepository.findAll();
    }

    public Training getTrainingById(Long id) {
        return trainingRepository.findById(id).orElseThrow();
    }

    public Training createTraining(TrainingDTO trainingDTO) {
        Training training = new Training();
        // 设置training属性
        return trainingRepository.save(training);
    }

    public Training updateTraining(Long id, TrainingDTO trainingDTO) {
        Training training = trainingRepository.findById(id).orElseThrow();
        // 更新training属性
        return trainingRepository.save(training);
    }

    public void deleteTraining(Long id) {
        trainingRepository.deleteById(id);
    }
}