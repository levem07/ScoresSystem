package com.scoressystem.test;

import com.scoressystem.mapper.ReportsMapper;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestReports {
    ReportsMapper reportsMapper = null;

    @Before
    public void init() {
        ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("applicationContext.xml");
        //此处：MyBatis框架底层使用内置的JDK动态代理设计模式，给TeacherMapper接口，自动生成了一个实现类(代理类) 的对象
        reportsMapper = beanFactory.getBean("reportsMapper", ReportsMapper.class);
    }

    @Test
    public void testGetReportsByStudentId() {
        Integer studentNo = 201723143; // 假设这是学生的学号
        System.out.println(reportsMapper.getReportsByStudentId(studentNo));
    }

}
