package com.mda.staffsystem.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mda.staffsystem.dto.EmployeeApplicationDTO;

@Repository
public class EmployeeApplicationDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final String BASE_SQL =
        "SELECT " +
        "a.app_id AS appId, " +
        "a.full_name AS fullName, " +
        "a.date_of_birth AS dateOfBirth, " +
        "a.gender, a.nationality, " +
        "a.ic_number AS icNumber, " +
        "a.email, a.phone, a.address, a.city, a.postcode, " +
        "a.position, a.dept_id AS deptId, " +
        "d.dept_name AS deptName, " +
        "a.join_date AS joinDate, " +
        "a.salary, a.employment_type AS employmentType, " +
        "a.education_level AS educationLevel, " +
        "a.institution, a.skills, " +
        "a.has_certification AS hasCertification, " +
        "a.lang_english AS langEnglish, " +
        "a.lang_malay AS langMalay, " +
        "a.lang_mandarin AS langMandarin, " +
        "a.remarks, a.status, " +
        "a.created_at AS createdAt " +
        "FROM employee_application a " +
        "LEFT JOIN department d ON a.dept_id = d.dept_id ";

    public List<EmployeeApplicationDTO> findAll() {
        return jdbcTemplate.query(BASE_SQL + "ORDER BY a.app_id DESC",
                new BeanPropertyRowMapper<>(EmployeeApplicationDTO.class));
    }

    public List<EmployeeApplicationDTO> findPage(int page, int size) {
        int offset = (page - 1) * size;
        return jdbcTemplate.query(BASE_SQL + "ORDER BY a.app_id DESC LIMIT ? OFFSET ?",
                new BeanPropertyRowMapper<>(EmployeeApplicationDTO.class), size, offset);
    }

    public int count() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM employee_application", Integer.class);
    }

    public EmployeeApplicationDTO findById(Long id) {
        return jdbcTemplate.queryForObject(BASE_SQL + "WHERE a.app_id = ?",
                new BeanPropertyRowMapper<>(EmployeeApplicationDTO.class), id);
    }

    public int save(EmployeeApplicationDTO dto) {
        String sql = "INSERT INTO employee_application " +
            "(full_name, date_of_birth, gender, nationality, ic_number, " +
            "email, phone, address, city, postcode, " +
            "position, dept_id, join_date, salary, employment_type, " +
            "education_level, institution, skills, has_certification, " +
            "lang_english, lang_malay, lang_mandarin, remarks, status) " +
            "VALUES (?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?,?, ?,?,?,?,?)";

        return jdbcTemplate.update(sql,
            dto.getFullName(), dto.getDateOfBirth(), dto.getGender(),
            dto.getNationality(), dto.getIcNumber(),
            dto.getEmail(), dto.getPhone(), dto.getAddress(),
            dto.getCity(), dto.getPostcode(),
            dto.getPosition(), dto.getDeptId(), dto.getJoinDate(),
            dto.getSalary(), dto.getEmploymentType(),
            dto.getEducationLevel(), dto.getInstitution(), dto.getSkills(),
            dto.getHasCertification(),
            dto.getLangEnglish(), dto.getLangMalay(), dto.getLangMandarin(),
            dto.getRemarks(), dto.getStatus());
    }

    public int update(EmployeeApplicationDTO dto) {
        String sql = "UPDATE employee_application SET " +
            "full_name=?, date_of_birth=?, gender=?, nationality=?, ic_number=?, " +
            "email=?, phone=?, address=?, city=?, postcode=?, " +
            "position=?, dept_id=?, join_date=?, salary=?, employment_type=?, " +
            "education_level=?, institution=?, skills=?, has_certification=?, " +
            "lang_english=?, lang_malay=?, lang_mandarin=?, remarks=?, status=? " +
            "WHERE app_id=?";

        return jdbcTemplate.update(sql,
            dto.getFullName(), dto.getDateOfBirth(), dto.getGender(),
            dto.getNationality(), dto.getIcNumber(),
            dto.getEmail(), dto.getPhone(), dto.getAddress(),
            dto.getCity(), dto.getPostcode(),
            dto.getPosition(), dto.getDeptId(), dto.getJoinDate(),
            dto.getSalary(), dto.getEmploymentType(),
            dto.getEducationLevel(), dto.getInstitution(), dto.getSkills(),
            dto.getHasCertification(),
            dto.getLangEnglish(), dto.getLangMalay(), dto.getLangMandarin(),
            dto.getRemarks(), dto.getStatus(),
            dto.getAppId());
    }

    public int delete(Long id) {
        return jdbcTemplate.update("DELETE FROM employee_application WHERE app_id=?", id);
    }
}
