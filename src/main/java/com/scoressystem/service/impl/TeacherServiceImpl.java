package com.scoressystem.service.impl;

import com.scoressystem.mapper.TeacherMapper;
import com.scoressystem.pojo.Teacher;
import com.scoressystem.service.TeacherService;

import java.util.List;


public class TeacherServiceImpl implements TeacherService {

    TeacherMapper teacherMapper;


    @Override
    public List<Teacher> findTeachers() {
        return teacherMapper.findAll();
    }

    @Override
    public Teacher getTeacherById(Integer teacherId) {
        return teacherMapper.findById(teacherId);
    }

    @Override
    public Teacher getTeacherByName(String userName, String password) {
        return teacherMapper.getTeacherByName(userName, password);
    }

    public void setTeacherMapper(TeacherMapper teacherMapper) {
        this.teacherMapper = teacherMapper;
    }
}
