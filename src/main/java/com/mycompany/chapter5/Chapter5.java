package com.mycompany.chapter5;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Chapter5 {

    public static void main(String[] args) {
      
        var context = new AnnotationConfigApplicationContext(Config.class);
        
        var c1 = context.getBean("commentService" ,commentService.class);
        
        var c2 = context.getBean("commentService", commentService.class);
        
        boolean c3 = c1==c2;
        
        System.out.println(c3);
    }
}
