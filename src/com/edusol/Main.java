package com.edusol;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        String path_loc="resources/applicationContext.xml";
        ApplicationContext context= new ClassPathXmlApplicationContext(path_loc);

       Student std= (Student) context.getBean("stdId");
       std.display();

       //1.  spring-beans-xxx.jar
//2.  spring-core-xxx.jar
//3.  spring-context-xxx.jar
//4.  common-logging-xxx.jar
//5.  spring-expression-xxx.jar

    }
}
