package com.shuai.hibernate.demo.entity;

import lombok.Data;

import java.util.Date;

@Data
public class User {
    private Long id;
    private String userName;
    private String loginName;
    private Short sex;
    private Long orgId;
    private String phone;
    private String email;
    private String idCard;
    private Date birthday;
    private Short status;
    private String password;
    private String passwordSalt;
    private Date passwordUpdateTime;
    private Date createTime;
    private Date updateTime;
    private Date deleteTime;
    private Long createBy;
    private Long updateBy;
    private String remark;

    public User() {
    }

}
