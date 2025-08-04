package com.scoressystem.test;

import com.scoressystem.pojo.Teacher;
import com.scoressystem.service.TeacherService;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class TestTeacherService {

    TeacherService teacherService;

    @Test
    public void test() {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        teacherService = context.getBean("teacherService", TeacherService.class);
        List<Teacher> teachers = teacherService.findTeachers();
        for (Teacher teacher : teachers) {
            System.out.println(teacher);
        }
    }
}
