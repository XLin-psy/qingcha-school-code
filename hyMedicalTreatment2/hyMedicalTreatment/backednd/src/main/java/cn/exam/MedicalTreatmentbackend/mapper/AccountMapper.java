package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.entity.AccountEntity;
import cn.exam.MedicalTreatmentbackend.model.AccountModel;
import org.springframework.stereotype.Component;

/**
 * 账户管理数据访问接口
 * 提供用户账户信息的查询、注册、更新、密码重置等数据库操作
 */
@Component
public interface AccountMapper {
    /**
     * 用户登录认证查询
     * @param uname 用户名
     * @return 账户模型对象，包含用户认证信息
     */
    AccountModel securityLogin(String uname);

    /**
     * 校验手机号是否已存在
     * @param phone 手机号
     * @return 存在数量，大于0表示存在
     */
    int checkPhone(String phone);

    /**
     * 重置用户密码
     * @param id 用户ID
     * @param pwd 新密码
     * @return 影响的行数，1表示成功，0表示失败
     */
    int resetPwd(Long id, String pwd);
    
    /**
     * 注册新账号
     * @param entity 账户实体对象，包含待注册的用户信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int regist(AccountEntity entity);

    /**
     * 更新账户信息
     * @param entity 账户实体对象，包含待更新的用户信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int updateAccount(AccountEntity entity);
}
