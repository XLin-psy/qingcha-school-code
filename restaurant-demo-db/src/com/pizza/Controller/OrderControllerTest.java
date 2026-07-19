package com.pizza.Controller;

import com.pizza.util.DbUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class OrderControllerTest {

    public static void main(String[] args) throws Exception {
        testFindById();
        testFindItems();
    }

    private static void testFindById() throws Exception {
        // 准备测试数据
        int id = 1;
        Object[] expectedData = new Object[]{id, "some data"};

        // 使用反射修改 DbUtils.queryObject 的行为
        Field queryObjectField = DbUtils.class.getDeclaredField("queryObject");
        queryObjectField.setAccessible(true);
        queryObjectField.set(null, expectedData);

        // 执行测试
        Object[] result = OrderController.findById(id);

        // 打印实际结果和预期结果，便于调试
        System.out.println("Expected Data: " + Arrays.toString(expectedData));
        System.out.println("Actual Result: " + Arrays.toString(result));
        System.out.println("Personal Info: 22090201125"); // 加入个人信息

        // 验证结果
        if (result == null || !Arrays.equals(expectedData, result)) {
            throw new AssertionError("testFindById failed. Expected: " + Arrays.toString(expectedData) + ", but got: " + Arrays.toString(result));
        } else {
            System.out.println("testFindById passed.");
        }
    }

    private static void testFindItems() throws Exception {
        // 准备测试数据
        Object orderId = 1;
        List<Object[]> expectedData = new ArrayList<>();
        expectedData.add(new Object[]{1, "dish1", 10.0, 2, 20.0, 1});
        expectedData.add(new Object[]{2, "dish2", 15.0, 1, 15.0, 1});

        // 使用反射修改 DbUtils.queryList 的行为
        Field queryListField = DbUtils.class.getDeclaredField("queryList");
        queryListField.setAccessible(true);
        queryListField.set(null, expectedData);

        // 执行测试
        List<Object[]> result = Collections.singletonList(OrderController.findItems(orderId));

        // 打印实际结果和预期结果，便于调试
        System.out.println("Expected Data: " + expectedData);
        System.out.println("Actual Result: " + result);
        System.out.println("Personal Info: 22090201125"); // 加入个人信息

        // 验证结果
        if (result == null || !result.equals(expectedData)) {
            throw new AssertionError("testFindItems failed. Expected: " + expectedData + ", but got: " + result);
        } else {
            System.out.println("testFindItems passed.");
        }
    }
}