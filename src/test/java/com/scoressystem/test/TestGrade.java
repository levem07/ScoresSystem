package com.scoressystem.test;

import com.scoressystem.mapper.GradeMapper;
import com.scoressystem.pojo.Grade;
import com.scoressystem.pojo.Teacher;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class TestGrade {
    GradeMapper gradeMapper = null;

    @Before
    public void init() {
        ApplicationContext beanFactory = new ClassPathXmlApplicationContext("applicationContext.xml");
        //此处：MyBatis框架底层使用内置的JDK动态代理设计模式，给TeacherMapper接口，自动生成了一个实现类(代理类) 的对象
        gradeMapper = beanFactory.getBean("gradeMapper", GradeMapper.class);
    }

    @Test
    public void testGetGradeByName() {
        String gname = "高一";
        Grade grade = gradeMapper.getGradeByName(gname);
        List<Teacher> teacherList = grade.getTeacherList();
        System.out.println(grade);
        for (Teacher teacher : teacherList) {
            System.out.println(teacher);
        }
    }

}
