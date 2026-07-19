package com.example.controller;

import com.example.dto.TrainingDTO;
import com.example.model.Training;
import com.example.repository.TrainingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainings")
public class TrainingController {
    @Autowired
    private TrainingRepository trainingRepository;

    @GetMapping
    public List<Training> getAllTrainings() {
        return trainingRepository.findAll();
    }

    @PostMapping
    public Training createTraining(@RequestBody TrainingDTO trainingDTO) {
        Training training = new Training();
        training.setName(trainingDTO.getName());
        training.setDescription(trainingDTO.getDescription());
        training.setTrainer(trainingDTO.getTrainer());
        training.setDuration(trainingDTO.getDuration());
        training.setLocation(trainingDTO.getLocation());
        return trainingRepository.save(training);
    }
    @GetMapping("/{id}")
    public Training getTrainingById(@PathVariable Long id) {
        return trainingRepository.findById(id).orElseThrow();
    }

    @GetMapping("/search")
    public List<Training> searchTrainings(@RequestParam String keyword) {
        return trainingRepository.searchByKeyword(keyword);
    }

    @PutMapping("/{id}")
    public Training updateTraining(@PathVariable Long id, @RequestBody Training trainingDetails) {
        Training training = trainingRepository.findById(id).orElseThrow();
        training.setName(trainingDetails.getName());
        training.setDescription(trainingDetails.getDescription());
        training.setTrainer(trainingDetails.getTrainer());
        training.setDuration(trainingDetails.getDuration());
        training.setLocation(trainingDetails.getLocation());
        return trainingRepository.save(training);
    }

    @DeleteMapping("/{id}")
    public void deleteTraining(@PathVariable Long id) {
        trainingRepository.deleteById(id);
    }
}