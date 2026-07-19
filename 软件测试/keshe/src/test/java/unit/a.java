package unit;

import com.example.controller.TrainingController;
import com.example.model.Training;
import com.example.repository.TrainingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// 使用Mockito扩展，用于模拟和注入Mock对象
@ExtendWith(MockitoExtension.class)
class TrainingControllerTest {

    // 模拟TrainingRepository接口
    @Mock
    private TrainingRepository trainingRepository;

    // 将模拟对象注入到TrainingController中
    @InjectMocks
    private TrainingController trainingController;

    /**
     * 测试获取所有培训记录功能
     * 验证：
     * 1. 返回列表大小符合预期
     * 2. 返回对象属性与模拟数据一致
     */
    @Test
    void getAllTrainings_ShouldReturnAll() {
        Training training = new Training();
        training.setName("Test Training");
        // 当调用repository的findAll方法时，返回模拟的包含一条记录的列表
        when(trainingRepository.findAll()).thenReturn(Arrays.asList(training));

        // 调用待测试方法
        List<Training> result = trainingController.getAllTrainings();

        // 断言 - 验证返回结果列表大小
        assertEquals(1, result.size(), "返回的培训记录数量应为1"); // 断言1
        // 断言 - 验证返回对象的名称属性
        assertEquals("Test Training", result.get(0).getName(), "培训名称应与模拟数据一致"); // 断言2
    }

    /**
     * 测试搜索培训记录功能（传入有效关键字）
     * 验证：
     * 1. 返回列表大小符合预期
     * 2. 验证repository的searchByKeyword方法被正确调用一次
     * 3. 验证repository的findAll方法未被调用
     */
    @Test
    void searchTrainings_WithKeyword_ShouldUseSearchMethod() {
        String keyword = "Java";
        Training training = new Training();
        training.setName("Java Programming");
        List<Training> mockResults = Arrays.asList(training);

        // 当调用repository的searchByKeyword方法并传入keyword时，返回模拟结果
        when(trainingRepository.searchByKeyword(keyword)).thenReturn(mockResults);

        // 调用待测试方法
        List<Training> result = trainingController.searchTrainings(keyword);

        // 断言 - 验证返回结果列表大小
        assertEquals(1, result.size(), "返回的培训记录数量应为1"); // 断言3
        // 验证 - 确保repository的searchByKeyword方法被调用一次
        verify(trainingRepository, times(1)).searchByKeyword(keyword); // 验证1
        // 验证 - 确保repository的findAll方法未被调用
        verify(trainingRepository, never()).findAll(); // 验证2
    }

    /**
     * 测试搜索培训记录功能（传入空关键字或仅空格关键字）
     * 验证：
     * 1. 返回列表非空
     * 2. 验证repository的findAll方法被调用两次
     * 3. 验证repository的searchByKeyword方法未被调用
     */
    @Test
    void searchTrainings_EmptyKeyword_ShouldFindAll() {
        Training training = new Training();
        training.setName("Default Training");
        List<Training> mockAllTrainings = Arrays.asList(training);

        // 当调用repository的findAll方法时，返回模拟的包含一条记录的列表
        when(trainingRepository.findAll()).thenReturn(mockAllTrainings);

        // 传入空关键字调用待测试方法
        List<Training> result1 = trainingController.searchTrainings("");
        // 传入仅空格的关键字调用待测试方法
        List<Training> result2 = trainingController.searchTrainings("   ");

        // 断言 - 验证返回结果列表非空
        assertFalse(result1.isEmpty(), "空关键字应返回所有培训"); // 断言4
        assertFalse(result2.isEmpty(), "仅空格关键字应返回所有培训"); // 断言5
        // 验证 - 确保repository的findAll方法被调用两次
        verify(trainingRepository, times(2)).findAll(); // 验证3
        // 验证 - 确保repository的searchByKeyword方法未被调用
        verify(trainingRepository, never()).searchByKeyword(anyString()); // 验证4
    }

    /**
     * 测试获取不存在的培训记录功能
     * 验证：
     * 1. 调用方法时抛出RuntimeException异常
     */
    @Test
    void getTrainingById_NonExistingId_ShouldThrow() {
        Long id = 999L;
        // 当调用repository的findById方法并传入id时，返回空Optional
        when(trainingRepository.findById(id)).thenReturn(Optional.empty());

        // 断言 - 验证调用方法时抛出RuntimeException异常
        assertThrows(RuntimeException.class, () -> {
            trainingController.getTrainingById(id);
        }, "获取不存在的培训记录应抛出RuntimeException"); // 断言6
    }

    /**
     * 测试删除培训记录功能
     * 验证：
     * 1. 验证repository的deleteById方法被调用
     */
    @Test
    void deleteTraining_ExistingId_ShouldInvokeDelete() {
        Long id = 1L;
        // 当调用repository的deleteById方法并传入id时，不执行任何操作（模拟成功删除）
        doNothing().when(trainingRepository).deleteById(id);

        // 调用待测试方法
        trainingController.deleteTraining(id);

        // 验证 - 确保repository的deleteById方法被调用
        verify(trainingRepository).deleteById(id); // 验证5
    }
}