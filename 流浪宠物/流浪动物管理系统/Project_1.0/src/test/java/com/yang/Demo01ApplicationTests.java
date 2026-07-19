package com.yang;

import com.yang.bean.Admin;
import com.yang.bean.AdoptRelationship;
import com.yang.bean.User;
import com.yang.mapper.AdminMapper;
import com.yang.mapper.AdoptRelationshipMapper;
import com.yang.mapper.AnimalMapper;
import com.yang.mapper.UserMapper;
import com.yang.service.AnimalService;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


@SpringBootTest
class Demo01ApplicationTests {

    @Autowired
    AdoptRelationshipMapper adoptRelationshipMapper;

    @Autowired
    SqlSessionFactory sqlSessionFactory;
    @Test
    void contextLoads() throws SQLException {
        SqlSession sqlSession = sqlSessionFactory.openSession();
        Connection connection = sqlSession.getConnection();
        boolean autoCommit = connection.getAutoCommit();
        System.out.println(autoCommit);
    }


    @Autowired
    AnimalService animalService;

    @Autowired
    AnimalMapper animalMapper;

    @Autowired
    AdminMapper adminMapper;
    @Test
    public void test_02() throws ParseException {
//        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        Date date = new Date();
//        String formatDate = sdf1.format(date);
//        System.out.println(formatDate);
//
//        System.out.println("============");


//        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        Date date = new Date();
//        java.sql.Date date1 = new java.sql.Date(date.getTime());
//        System.out.println(date1);
//        String formatDate = sdf1.format(date1);
//        int i = adminMapper.updateAdminLastLoginDate(1, date);
//        if(i!=0)
//        {
//            System.out.println("更新成功");
//        }
//        else
//        {
//            System.out.println("更新失败");
//        }

        Admin admin = adminMapper.getAdminByAccountAndPassword("520", "520");
        System.out.println(admin);


    }

    @Autowired
    private UserMapper userMapper;
    @Test
    public void test_0()
    {
        List<User> allUser = userMapper.getAllUser();
        System.out.println(allUser);
    }

}
