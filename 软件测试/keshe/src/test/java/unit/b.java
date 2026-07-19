package unit;

import com.example.dto.TrainingDTO;
import com.example.model.Training;
import com.example.repository.TrainingRepository;
import com.example.service.TrainingService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class b {

    @Mock
    private TrainingRepository trainingRepository;

    @InjectMocks
    private TrainingService trainingService;

    // 修复后的创建培训测试
    @Test
    void createTraining_ShouldSaveTraining() {
        TrainingDTO dto = new TrainingDTO();
        dto.setName("Java Basics");
        dto.setDuration("2 days");

        // 创建并配置模拟返回的Training对象
        Training mockTraining = new Training();
        mockTraining.setId(1L);
        mockTraining.setName(dto.getName());
        mockTraining.setDuration(dto.getDuration());

        // 模拟repository的save方法返回配置好的对象
        when(trainingRepository.save(any(Training.class))).thenReturn(mockTraining);

        Training result = trainingService.createTraining(dto);

        verify(trainingRepository, times(1)).save(any(Training.class));
        assertNotNull(result);
        assertEquals("Java Basics", result.getName());
        assertEquals("2 days", result.getDuration());
    }

    // 修复后的更新培训测试
    @Test
    void updateTraining_WithExistingId_ShouldUpdateAllFields() {
        Long id = 1L;
        Training existing = new Training();
        existing.setId(id);
        existing.setName("Old Name"); // 设置初始值以便验证更新

        when(trainingRepository.findById(id)).thenReturn(Optional.of(existing));

        TrainingDTO dto = new TrainingDTO();
        dto.setName("Updated");
        dto.setDescription("New Desc");
        dto.setTrainer("John Doe");
        dto.setDuration("3 days");
        dto.setLocation("Room 101");

        // 创建并配置模拟返回的更新后的Training对象
        Training updatedTraining = new Training();
        updatedTraining.setId(id);
        updatedTraining.setName(dto.getName());
        updatedTraining.setDescription(dto.getDescription());
        updatedTraining.setTrainer(dto.getTrainer());
        updatedTraining.setDuration(dto.getDuration());
        updatedTraining.setLocation(dto.getLocation());

        // 模拟repository的save方法返回更新后的对象
        when(trainingRepository.save(any(Training.class))).thenReturn(updatedTraining);

        Training result = trainingService.updateTraining(id, dto);

        // 验证所有字段都被正确更新
        assertEquals("Updated", result.getName());
        assertEquals("New Desc", result.getDescription());
        assertEquals("John Doe", result.getTrainer());
        assertEquals("3 days", result.getDuration());
        assertEquals("Room 101", result.getLocation());
        verify(trainingRepository, times(1)).save(any(Training.class));
    }

    @Test
    void updateTraining_WithNonExistingId_ShouldThrowException() {
        Long id = 99L;
        when(trainingRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            trainingService.updateTraining(id, new TrainingDTO());
        });
    }
}