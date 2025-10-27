package com.dhg.springboot.demosecurity.dao;

import com.dhg.springboot.demosecurity.entity.User;

public interface UserDao {

    User findByUserName(String userName);

    void save(User theUser);
}
