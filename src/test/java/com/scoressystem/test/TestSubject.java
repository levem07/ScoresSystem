package com.scoressystem.test;

import com.scoressystem.mapper.ReportsMapper;
import com.scoressystem.mapper.ScoresMapper;
import com.scoressystem.pojo.Scores;
import com.scoressystem.service.ScoresService;
import org.apache.ibatis.annotations.Mapper;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.annotation.Resource;

public class TestSubject {
    @Resource
    ScoresService scoresService;

    @Test
    public void testSubject() {
        Scores existingScore = scoresService.getScoreById(1);
        System.out.println("Existing Score: " + existingScore);
    }

    ScoresMapper scoresMapper = null;

    @Before
    public void init() {
        ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("applicationContext.xml");
        //此处：MyBatis框架底层使用内置的JDK动态代理设计模式，给TeacherMapper接口，自动生成了一个实现类(代理类) 的对象
        scoresMapper = beanFactory.getBean("scoresMapper", ScoresMapper.class);
    }

    @Test
    public void testGetScoreByStuIdAndSubId() {
        Integer stuId = 1; // 假设这是学生的ID
        Integer subId = 1; // 假设这是科目的ID
        Scores score = scoresMapper.getScoreByStuIdAndSubId(123456, 4);
        System.out.println(score);
    }
}
