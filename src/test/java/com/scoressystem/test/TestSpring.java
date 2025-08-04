package com.scoressystem.test;

import com.scoressystem.pojo.Teacher;
import org.junit.Test;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestSpring {

    @Test
    public void test1() {
        BeanFactory beanFactory = new ClassPathXmlApplicationContext("applicationContext.xml");
        Teacher teacher = beanFactory.getBean("s1",Teacher.class);
        System.out.println(teacher);
    }
}
