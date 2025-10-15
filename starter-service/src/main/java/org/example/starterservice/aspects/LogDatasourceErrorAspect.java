package org.example.starterservice.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.example.starterservice.annotation.LogDatasourceError;
import org.example.starterservice.entity.ErrorLog;
import org.example.starterservice.service.LogProducer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;
import java.io.StringWriter;

import static org.example.starterservice.service.LogProducer.getErrorLog;

@Aspect
public class LogDatasourceErrorAspect {

    private final LogProducer logProducer;

    @Value("${spring.application.name}")
    private String serviceName;

    public LogDatasourceErrorAspect(LogProducer logProducer) {
        this.logProducer = logProducer;
    }

    @AfterThrowing(pointcut = "@annotation(logAnnotation)", throwing = "ex")
    public void handleException(JoinPoint joinPoint, LogDatasourceError logAnnotation, Throwable ex) {
        StringWriter sw = new StringWriter();
        ex.printStackTrace(new PrintWriter(sw));

        ErrorLog log = getErrorLog(joinPoint, logAnnotation, ex, sw);

        System.err.println("Ошибка [" + serviceName + "]: " + ex.getMessage());

        logProducer.send(serviceName, log);
    }
}
