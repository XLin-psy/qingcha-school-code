package com.qst.pojo;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private Integer id;
    private String realname;
    private String uname;
    private String pwd;
    private String phonenumber;
    private Date updatetime;
    private Date createtime;
    private String utype;
}
