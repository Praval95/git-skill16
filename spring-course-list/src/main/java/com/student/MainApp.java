package com.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext ctx =
            new ClassPathXmlApplicationContext("applicationContext.xml");

        StudentCourses s1 = (StudentCourses) ctx.getBean("sc1");
        StudentCourses s2 = (StudentCourses) ctx.getBean("sc2");

        s1.print();
        s2.print();
    }
}
