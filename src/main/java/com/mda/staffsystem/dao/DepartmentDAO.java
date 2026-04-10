package com.mda.staffsystem.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mda.staffsystem.dto.DepartmentDTO;

@Repository
public class DepartmentDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<DepartmentDTO> findAll() {
        return jdbcTemplate.query(
            "SELECT dept_id AS deptId, dept_name AS deptName FROM department ORDER BY dept_name",
            new BeanPropertyRowMapper<>(DepartmentDTO.class));
    }
}
