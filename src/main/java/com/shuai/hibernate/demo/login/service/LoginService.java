package com.shuai.hibernate.demo.login.service;

public interface LoginService {
    /**
     * 基本认证方法，true 表示认证通过
     */
    boolean authenticate(String username, String password);
}
