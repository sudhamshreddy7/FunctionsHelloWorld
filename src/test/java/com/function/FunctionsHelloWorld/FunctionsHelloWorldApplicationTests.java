package com.function.FunctionsHelloWorld;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.function.FunctionsHelloWorld.Handler.CustomHandler;
import com.function.FunctionsHelloWorld.Handler.DefaultHandler;


import static org.junit.jupiter.api.Assertions.assertNotNull;

class FunctionsHelloWorldApplicationTests {

    @Test
    void contextLoads() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        CustomHandler customHandler = context.getBean(CustomHandler.class);
        DefaultHandler defaultHandler = context.getBean(DefaultHandler.class);

        assertNotNull(customHandler);
        assertNotNull(defaultHandler);
    }
}
