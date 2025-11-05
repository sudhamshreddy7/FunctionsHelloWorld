package com.function.FunctionsHelloWorld;

import com.function.FunctionsHelloWorld.Handler.CustomHandler;
import com.function.FunctionsHelloWorld.Handler.DefaultHandler;
import com.microsoft.azure.functions.*;
import com.microsoft.azure.functions.annotation.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class FunctionsHelloWorldApplication {

	private static final ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
    private final CustomHandler customMessageHandler = context.getBean(CustomHandler.class);
    private final DefaultHandler defaultMessageHandler = context.getBean(DefaultHandler.class);

    @FunctionName("MessageFunction")
    public HttpResponseMessage run(
            @HttpTrigger(
                    name = "req",
                    methods = {HttpMethod.GET, HttpMethod.POST},
                    authLevel = AuthorizationLevel.ANONYMOUS)
            HttpRequestMessage<String> request,
            final ExecutionContext contextLogger) {

        String message = request.getQueryParameters().get("message");
        if (message == null && request.getBody() != null) {
            message = request.getBody();
        }

        String outputMessage = (message == null || message.isBlank())
                ? defaultMessageHandler.handle(null)
                : customMessageHandler.handle(message);

        contextLogger.getLogger().info(outputMessage);

        return request.createResponseBuilder(HttpStatus.OK)
                .body("Message processed successfully: " + outputMessage)
                .build();
    }
}
