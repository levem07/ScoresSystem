package com.scoressystem.service.impl;

import com.scoressystem.mapper.StudentMapper;
import com.scoressystem.pojo.Student;
import com.scoressystem.service.StudentService;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class StudentServiceImpl implements StudentService {

    StudentMapper studentMapper;

    @Override
    public List<Student> selectAllStudentsByPage(Map<String, Object> map) {
        return studentMapper.selectAllStudentsByPage(map);
    }

    @Override
    public long selectAllStudentsCount(Map<String, Object> map) {
        return studentMapper.selectAllStudentsCount(map);
    }

    @Override
    public int deleteStudentById(Integer studentNo) {
        return  studentMapper.deleteStudentById(studentNo);
    }

    @Override
    public List<Student> getAllStudentsBySname(String studentName) {
        return studentMapper.getAllStudentsBySname(studentName);
    }

    @Override
    public int updateStudent(Student student) {
        return studentMapper.updateStudent(student);
    }

    @Override
    public int addStudent(Student student) {
        return studentMapper.addStudent(student);
    }

    @Override
    public Student getStudentById(Integer studentNo) {
        return studentMapper.getStudentById(studentNo);
    }


    public void setStudentMapper(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }


}
