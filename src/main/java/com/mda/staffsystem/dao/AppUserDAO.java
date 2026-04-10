package com.mda.staffsystem.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mda.staffsystem.dto.AppUserDTO;

@Repository
public class AppUserDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public AppUserDTO login(String username, String password) {

        String sql = "SELECT " +
                     "user_id AS userId, " +
                     "username, password, full_name AS fullName, status " +
                     "FROM app_user " +
                     "WHERE username = ? AND password = ? AND status = 1";

        try {
            return jdbcTemplate.queryForObject(sql,
                    new BeanPropertyRowMapper<>(AppUserDTO.class),
                    username, password);
        } catch (Exception e) {
            return null;
        }
    }
}