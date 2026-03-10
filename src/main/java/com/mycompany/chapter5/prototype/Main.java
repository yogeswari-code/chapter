
package com.mycompany.chapter5.prototype;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    
    public static void main(String[] args){
    
        var context = new AnnotationConfigApplicationContext(Config.class);
        
       var v1 = context.getBean(CommentService.class);
       var v2 = context.getBean(CommentService.class);
       
       boolean b1 = v1.getCommentRepository()== v2.getCommentRepository();
       
       System.out.println(b1);
        
    }
}
