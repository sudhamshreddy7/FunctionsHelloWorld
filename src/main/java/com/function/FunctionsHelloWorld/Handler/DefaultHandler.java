package com.function.FunctionsHelloWorld.Handler;

import org.springframework.stereotype.Component;

@Component
public class DefaultHandler implements BaseHandler{
    @Override
    public String handle(String message) {
        return "Hello World without any input message";
    }
}
