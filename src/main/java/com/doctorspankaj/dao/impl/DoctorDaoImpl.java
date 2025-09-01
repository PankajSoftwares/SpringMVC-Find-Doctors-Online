package com.doctorspankaj.dao;

import com.doctorspankaj.model.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DoctorDaoImpl implements DoctorDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public Doctor getByName(String doctorName) {
        String sql = "SELECT * FROM DoctorsDetails WHERE doctorName = ?";
        return jdbcTemplate.queryForObject(
                sql,
                new Object[]{doctorName},
                new BeanPropertyRowMapper<>(Doctor.class)
        );
    }

    @Override
    public Doctor getByRegistrationNumber(String regNo) {
        String sql = "SELECT * FROM DoctorsDetails WHERE doctorRegistrationNumber = ?";
        return jdbcTemplate.queryForObject(
                sql,
                new Object[]{regNo},
                new BeanPropertyRowMapper<>(Doctor.class)
        );
    }
}



//package com.doctorspankaj.dao;
//
//import com.doctorspankaj.model.Doctor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.core.RowMapper;
//import org.springframework.stereotype.Repository;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//@Repository
//public class DoctorDaoImpl implements DoctorDao {
//
//    @Autowired
//    private JdbcTemplate jdbcTemplate;
//
//    private RowMapper<Doctor> rowMapper = new RowMapper<Doctor>() {
//        @Override
//        public Doctor mapRow(ResultSet rs, int rowNum) throws SQLException {
//            Doctor doctor = new Doctor();
//            doctor.setId(rs.getInt("id"));
//            doctor.setDoctorName(rs.getString("doctorName"));
//            doctor.setDoctorRegistrationNumber(rs.getString("doctorRegistrationNumber"));
//            doctor.setQualification(rs.getString("qualification"));
//            doctor.setGender(rs.getString("gender"));
//            return doctor;
//        }
//    };
//
//    @Override
//    public Doctor getByName(String doctorName) {
//        String sql = "SELECT * FROM DoctorsDetails WHERE doctorName = ?";
//        return jdbcTemplate.queryForObject(sql, rowMapper, doctorName);
//    }
//
//    @Override
//    public Doctor getByRegistrationNumber(String regNo) {
//        String sql = "SELECT * FROM DoctorsDetails WHERE doctorRegistrationNumber = ?";
//        return jdbcTemplate.queryForObject(sql, rowMapper, regNo);
//    }
//}
//
//
//
////package com.doctorspankaj.dao;
////
////import com.doctorspankaj.model.Doctor;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.jdbc.core.JdbcTemplate;
////import org.springframework.jdbc.core.RowMapper;
////import org.springframework.stereotype.Repository;
////
////import java.sql.ResultSet;
////import java.sql.SQLException;
////
////@Repository
////public class DoctorDaoImpl implements DoctorDao {
////
////    @Autowired
////    private JdbcTemplate jdbcTemplate;
////
////    private RowMapper<Doctor> rowMapper = new RowMapper<Doctor>() {
////        @Override
////        public Doctor mapRow(ResultSet rs, int rowNum) throws SQLException {
////            Doctor doctor = new Doctor();
////            doctor.setId(rs.getInt("id"));
////            doctor.setDoctorName(rs.getString("doctorName"));
////            doctor.setDoctorRegistrationNumber(rs.getString("doctorRegistrationNumber"));
////            doctor.setQualification(rs.getString("qualification"));
////            doctor.setGender(rs.getString("gender"));
////            return doctor;
////        }
////    };
////
////    @Override
////    public Doctor getByName(String doctorName) {
////        String sql = "SELECT * FROM DoctorsDetails WHERE doctorName = ?";
////        return jdbcTemplate.queryForObject(sql, rowMapper, doctorName);
////    }
////
////    @Override
////    public Doctor getByRegistrationNumber(String regNo) {
////        String sql = "SELECT * FROM DoctorsDetails WHERE doctorRegistrationNumber = ?";
////        return jdbcTemplate.queryForObject(sql, rowMapper, regNo);
////    }
////}
////
////
//////package com.doctorspankaj.dao.impl;
//////
//////import com.doctorspankaj.dao.DoctorDao;
//////import com.doctorspankaj.model.Doctor;
//////import org.springframework.beans.factory.annotation.Autowired;
//////import org.springframework.jdbc.core.BeanPropertyRowMapper;
//////import org.springframework.jdbc.core.JdbcTemplate;
//////import org.springframework.stereotype.Repository;
//////
//////@Repository
//////public class DoctorDaoImpl implements DoctorDao {
//////
//////    @Autowired
//////    private JdbcTemplate jdbcTemplate;
//////
//////    @Override
//////    public Doctor getByName(String doctorName) {
//////        String sql = "SELECT * FROM DoctorsDetails WHERE doctorName = ?";
//////        return jdbcTemplate.queryForObject(
//////                sql,
//////                new Object[]{doctorName},
//////                new BeanPropertyRowMapper<>(Doctor.class)
//////        );
//////    }
//////
//////    @Override
//////    public Doctor getByRegistrationNumber(String regNo) {
//////        String sql = "SELECT * FROM DoctorsDetails WHERE doctorRegistrationNumber = ?";
//////        return jdbcTemplate.queryForObject(
//////                sql,
//////                new Object[]{regNo},
//////                new BeanPropertyRowMapper<>(Doctor.class)
//////        );
//////    }
//////}
