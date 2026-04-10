package com.mda.staffsystem.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mda.staffsystem.dto.StaffDTO;

@Repository
public class StaffDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // =============================
    // BASE SELECT (REUSABLE 🔥)
    // =============================
    private final String BASE_SQL =
            "SELECT " +
            "s.staff_id AS staffId, " +
            "s.staff_no AS staffNo, " +
            "s.staff_name AS staffName, " +
            "s.staff_age AS staffAge, " +
            "s.gender, " +
            "s.status, " +
            "s.role_id AS roleId, " +
            "s.dept_id AS deptId, " +
            "r.role_name AS roleName, " +
            "d.dept_name AS deptName " +
            "FROM staff s " +
            "LEFT JOIN role r ON s.role_id = r.role_id " +
            "LEFT JOIN department d ON s.dept_id = d.dept_id ";

    // =============================
    // GET ALL (FOR SIMPLE USE)
    // =============================
    public List<StaffDTO> findAll() {

        String sql = BASE_SQL + " ORDER BY s.staff_id DESC";

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(StaffDTO.class));
    }

    // =============================
    // PAGINATION (API STYLE 🔥)
    // =============================
    public List<StaffDTO> findPage(Integer page, Integer size) {

        Integer offset = (page - 1) * size;

        String sql = BASE_SQL + " ORDER BY s.staff_id DESC LIMIT ? OFFSET ?";

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(StaffDTO.class),
                size, offset);
    }

    // =============================
    // COUNT
    // =============================
    public Integer count() {
        return jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM staff",
                Integer.class
        );
    }

    // =============================
    // GET BY ID
    // =============================
    public StaffDTO findById(Long id) {

        String sql = BASE_SQL + " WHERE s.staff_id = ?";

        return jdbcTemplate.queryForObject(sql,
                new BeanPropertyRowMapper<>(StaffDTO.class),
                id);
    }

    // =============================
    // INSERT
    // =============================
    public Integer save(StaffDTO staff) {

        String sql = "INSERT INTO staff " +
                "(staff_no, staff_name, staff_age, gender, status, role_id, dept_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(sql,
                staff.getStaffNo(),
                staff.getStaffName(),
                staff.getStaffAge(),
                staff.getGender(),
                staff.getStatus(),
                staff.getRoleId(),
                staff.getDeptId());
    }

    // =============================
    // UPDATE
    // =============================
    public Integer update(StaffDTO staff) {

        String sql = "UPDATE staff SET " +
                "staff_no=?, staff_name=?, staff_age=?, gender=?, status=?, role_id=?, dept_id=? " +
                "WHERE staff_id=?";

        return jdbcTemplate.update(sql,
                staff.getStaffNo(),
                staff.getStaffName(),
                staff.getStaffAge(),
                staff.getGender(),
                staff.getStatus(),
                staff.getRoleId(),
                staff.getDeptId(),
                staff.getStaffId());
    }

    // =============================
    // DELETE
    // =============================
    public Integer delete(Long id) {

        String sql = "DELETE FROM staff WHERE staff_id=?";

        return jdbcTemplate.update(sql, id);
    }
}