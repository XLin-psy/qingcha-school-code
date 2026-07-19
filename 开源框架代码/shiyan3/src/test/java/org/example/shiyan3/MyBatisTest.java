package org.example.shiyan3;

import org.example.shiyan3.entity.Question;
import org.example.shiyan3.entity.User;
import org.example.shiyan3.entity.UserProfile;
import org.example.shiyan3.mapper.QuestionMapper;
import org.example.shiyan3.mapper.UserMapper;
import org.example.shiyan3.mapper.UserProfileMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class Shiyan3ApplicationTests {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Autowired
    private QuestionMapper questionMapper;

    private String getRandomUsername() {
        return "user_" + UUID.randomUUID().toString().substring(0, 8);
    }

    private String getRandomEmail() {
        return "email_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    @BeforeEach
    void setUp() {
        // 可选的清理逻辑，如果使用@Transactional则不需要
        // questionMapper.deleteQuestionsByUserId(1);
        // userProfileMapper.deleteUserProfileByUserId(1);
        // userMapper.deleteUser(1);
    }

    @Test
    void testUserCRUD() {
        // 创建用户
        String username = getRandomUsername();
        User user = new User();
        user.setUsername(username);
        user.setPassword("testpass");

        // 测试插入
        int insertResult = userMapper.insertUser(user);
        assertEquals(1, insertResult);
        assertNotNull(user.getId());

        // 测试查询
        User retrievedUser = userMapper.getUserById(user.getId());
        assertNotNull(retrievedUser);
        assertEquals(username, retrievedUser.getUsername());
        assertEquals("testpass", retrievedUser.getPassword());

        // 测试更新
        retrievedUser.setPassword("newpassword");
        int updateResult = userMapper.updateUser(retrievedUser);
        assertEquals(1, updateResult);

        User updatedUser = userMapper.getUserById(user.getId());
        assertEquals("newpassword", updatedUser.getPassword());

        // 测试删除
        int deleteResult = userMapper.deleteUser(user.getId());
        assertEquals(1, deleteResult);

        User deletedUser = userMapper.getUserById(user.getId());
        assertNull(deletedUser);
    }

    @Test
    void testUserProfileCRUD() {
        // 创建用户
        String username = getRandomUsername();
        User user = new User();
        user.setUsername(username);
        user.setPassword("profilepass");
        userMapper.insertUser(user);

        // 创建用户资料
        String email = getRandomEmail();
        UserProfile profile = new UserProfile();
        profile.setUserId(user.getId());
        profile.setEmail(email);
        profile.setPhone("13800138000");

        // 测试插入
        int insertResult = userProfileMapper.insertUserProfile(profile);
        assertEquals(1, insertResult);
        assertNotNull(profile.getId());

        // 测试查询
        UserProfile retrievedProfile = userProfileMapper.getUserProfileByUserId(user.getId());
        assertNotNull(retrievedProfile);
        assertEquals(email, retrievedProfile.getEmail());
        assertEquals("13800138000", retrievedProfile.getPhone());

        // 测试更新
        retrievedProfile.setEmail("updated@example.com");
        int updateResult = userProfileMapper.updateUserProfile(retrievedProfile);
        assertEquals(1, updateResult);

        UserProfile updatedProfile = userProfileMapper.getUserProfileByUserId(user.getId());
        assertEquals("updated@example.com", updatedProfile.getEmail());

        // 测试删除
        int deleteResult = userProfileMapper.deleteUserProfile(retrievedProfile.getId());
        assertEquals(1, deleteResult);

        UserProfile deletedProfile = userProfileMapper.getUserProfileByUserId(user.getId());
        assertNull(deletedProfile);
    }

    @Test
    void testQuestionCRUD() {
        // 创建用户
        String username = getRandomUsername();
        User user = new User();
        user.setUsername(username);
        user.setPassword("questionpass");
        userMapper.insertUser(user);

        // 创建问题
        Question question = new Question();
        question.setUserId(user.getId());
        question.setTitle("Test Question Title");
        question.setContent("This is a test question content");

        // 测试插入
        int insertResult = questionMapper.insertQuestion(question);
        assertEquals(1, insertResult);
        assertNotNull(question.getId());

        // 测试查询
        Question retrievedQuestion = questionMapper.getQuestionById(question.getId());
        assertNotNull(retrievedQuestion);
        assertEquals("Test Question Title", retrievedQuestion.getTitle());
        assertEquals("This is a test question content", retrievedQuestion.getContent());

        // 测试用户问题列表查询
        List<Question> userQuestions = questionMapper.getQuestionsByUserId(user.getId());
        assertEquals(1, userQuestions.size());
        assertEquals(question.getId(), userQuestions.get(0).getId());

        // 测试更新
        retrievedQuestion.setTitle("Updated Question Title");
        int updateResult = questionMapper.updateQuestion(retrievedQuestion);
        assertEquals(1, updateResult);

        Question updatedQuestion = questionMapper.getQuestionById(question.getId());
        assertEquals("Updated Question Title", updatedQuestion.getTitle());

        // 测试删除
        int deleteResult = questionMapper.deleteQuestion(question.getId());
        assertEquals(1, deleteResult);

        Question deletedQuestion = questionMapper.getQuestionById(question.getId());
        assertNull(deletedQuestion);
    }

    @Test
    void testUserWithAssociations() {
        // 创建用户
        String username = getRandomUsername();
        User user = new User();
        user.setUsername(username);
        user.setPassword("associationpass");
        userMapper.insertUser(user);

        // 创建用户资料
        String email = getRandomEmail();
        UserProfile profile = new UserProfile();
        profile.setUserId(user.getId());
        profile.setEmail(email);
        userProfileMapper.insertUserProfile(profile);

        // 创建问题1
        Question question1 = new Question();
        question1.setUserId(user.getId());
        question1.setTitle("Association Question 1");
        question1.setContent("Content for question 1");
        questionMapper.insertQuestion(question1);

        // 创建问题2
        Question question2 = new Question();
        question2.setUserId(user.getId());
        question2.setTitle("Association Question 2");
        question2.setContent("Content for question 2");
        questionMapper.insertQuestion(question2);

        // 测试关联查询
        User userWithAssociations = userMapper.getUserWithAssociations(user.getId());
        assertNotNull(userWithAssociations);

        // 验证用户基本信息
        assertEquals(username, userWithAssociations.getUsername());

        // 验证用户资料关联
        assertNotNull(userWithAssociations.getUserProfile());
        assertEquals(email, userWithAssociations.getUserProfile().getEmail());

        // 验证问题列表关联
        assertNotNull(userWithAssociations.getQuestions());
        assertEquals(2, userWithAssociations.getQuestions().size());

        // 验证问题内容
        List<Question> questions = userWithAssociations.getQuestions();
        assertTrue(questions.stream().anyMatch(q -> "Association Question 1".equals(q.getTitle())));
        assertTrue(questions.stream().anyMatch(q -> "Association Question 2".equals(q.getTitle())));
    }
}