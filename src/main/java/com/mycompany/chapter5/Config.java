package com.mycompany.chapter5;

import org.springframework.context.annotation.*;

@Configuration
public class Config {
    //SingletonScope
    
    @Bean 

public commentService commentService() {
return new commentService();
}
}
