package com.example.keshe.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


/*核心配置类（标记为Spring配置类）：
        **@Configuration 注解作用：
        **1.告诉Spring这是一个配置类，替代传统XML配置
 **2.类中方法可用于定义Bean或扩展框架配置（
如本类配置Spring MVC）
        **3.自动被Spring扫描（需在@ComponentScan范围内）
        **/
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    // 注入配置文件中的文件上传目录（关键配置注入）：
    // @Value 注解作用：
    // 1. 从application.properties中读取键为`file.upload-dir`的值
    // 2. 注入到`uploadDir`字段，实现配置外部化（无需硬编码路径）
    // 3. 支持${}占位符，可读取环境变量、系统属性等
    // 3. 注入配置：从application.properties读取文件上传目录
    @Value("${file.upload-dir}")
    private String uploadDir;

    /**
     * 4. 核心方法：添加资源处理器
     * 作用：将浏览器访问的虚拟路径 映射到 服务器物理存储路径
     * 场景：解决前端通过URL访问上传文件（如头像、附件）的问题
     */

   /*
            **1.明确标识该方法覆盖父接口（WebMvcConfigurer）的抽象方法
     **2.编译器会检查方法签名是否匹配，避免拼写错误
     **3.提高代码可读性，清晰表达"这是一个重写方法"
    */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // 5. 路径标准化处理（关键兼容性逻辑）：
        // 确保路径以斜杠结尾（Linux/Mac需要），并统一路径分隔符（兼容Windows）
        String path = uploadDir.endsWith("/") ? uploadDir : uploadDir + "/"; // 补全结尾斜杠
        path = "file:" + path.replace("\\", "/"); // 转换为Spring识别的文件协议路径，替换Windows反斜杠

        // 6. 核心映射配置：
        // 浏览器访问：http://localhost:8080/uploads/xxx.jpg
        // 实际映射：file:/Users/xxx/upload/xxx.jpg （Linux/Mac）

        registry.addResourceHandler("/uploads/**") // 7. 虚拟访问路径（前端使用）
                .addResourceLocations(path); // 8. 物理存储路径（服务器文件系统）

        // 9. 调试日志（开发阶段重要）：
        // 启动时打印映射关系，方便排查路径配置错误
        System.out.println("------------------------------------------");
        System.out.println("[DEBUG] 静态资源映射配置：");
        System.out.println("访问路径模式: /uploads/**"); // 前端请求的URL模式
        System.out.println("物理存储路径: " + path); // 实际文件存储位置
        System.out.println("------------------------------------------");
    }
}