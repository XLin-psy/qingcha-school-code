package cn.exam.MedicalTreatmentbackend;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 启动类
 */

@MapperScan("cn.exam.MedicalTreatmentbackend")
@SpringBootApplication
public class hyMTApplication {

    public static void main(String[] args) {
        SpringApplication.run(hyMTApplication.class, args);
    }

}
