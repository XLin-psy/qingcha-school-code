package com.example.mqrabbit;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import java.io.IOException;
import java.util.concurrent.TimeoutException;
@SpringBootTest
public class ProducerDemo {
    @Test
    public void Producer() throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);
        factory.setUsername("guest");
        factory.setPassword("guest");
        factory.setVirtualHost("/");
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();
        channel.exchangeDeclare("test_exchange", "direct", true, false, null);
        channel.queueDeclare("test_queue", true, false, false, null);
        channel.queueBind("test_queue", "test_exchange", "test_queue");
        channel.basicPublish("test_exchange", "test_queue", null, "hello rabbitmq".getBytes());
        channel.close();
        connection.close();

        System.out.println("创建producer成功");
    }

}