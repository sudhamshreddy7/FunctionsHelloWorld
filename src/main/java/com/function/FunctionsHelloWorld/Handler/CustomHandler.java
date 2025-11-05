package com.function.FunctionsHelloWorld.Handler;
import org.springframework.stereotype.Component;


@Component
public class CustomHandler implements BaseHandler{
    
    @Override
    public String handle(String message) {
        return "Hello World with Custom message " + message;
    }
}
