package com.shuai.hibernate.demo.dao;

import com.shuai.hibernate.demo.entity.User;

import java.util.List;

public interface UserDao {


    Long save(User user);

    User findById(Long id);

    List<User> findAll();


    void update(User user);

    void delete(User user);


    User findByUsername(String username);

    User findByLoginName(String username);
}
