package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.Account;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

/**
 * 账户模型类
 * 继承自Account类并实现UserDetails接口，用于Spring Security认证
 */
@Getter
public class AccountModel extends Account implements UserDetails {
    /**
     * 用户真实姓名
     */
    private String urealName;
    
    /**
     * 用户所拥有的权限集合
     */
    private Collection<? extends GrantedAuthority> authorities;

    /**
     * 无参构造函数
     */
    public AccountModel() {
    }
    
    /**
     * 有参构造函数，用于初始化账户模型
     * @param id 用户ID
     * @param uname 用户名
     * @param realname 真实姓名
     * @param pwd 密码
     * @param utype 用户类型
     * @param authorities 权限集合
     */
    public AccountModel(Long id, String uname, String realname, String pwd, String utype, Collection<? extends GrantedAuthority> authorities) {
        this.setId(id);
        this.setUname(uname);
        this.setPwd(pwd);  // 设置密码字段
        this.setUtype(utype);
        this.urealName = realname;
        this.authorities = authorities;
    }

    /**
     * 获取用户权限集合
     * @return 权限集合，如果为空则返回空列表
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities != null ? authorities : Collections.emptyList();
    }

    /**
     * 获取用户密码
     * @return 用户密码
     */
    @Override
    public String getPassword() {
        return this.getPwd();
    }

    /**
     * 获取用户名
     * @return 用户名
     */
    @Override
    public String getUsername() {
        return this.getUname();
    }

    /**
     * 账户是否未过期
     * @return 始终返回true，表示账户未过期
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * 账户是否未锁定
     * @return 始终返回true，表示账户未锁定
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * 凭证是否未过期
     * @return 始终返回true，表示凭证未过期
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * 账户是否启用
     * @return 始终返回true，表示账户已启用
     */
    @Override
    public boolean isEnabled() {
        return true;
    }
}
