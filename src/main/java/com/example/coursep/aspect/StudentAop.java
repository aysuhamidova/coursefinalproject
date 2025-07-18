package com.example.coursep.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.stream.Collectors;

@Aspect
@Component
public class StudentAop {

    @Before("execution(* com.example.coursep.service.*.*(..))")
    public void logServiceMethods(JoinPoint joinPoint) {
        String serviceName = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String args = Arrays.stream(joinPoint.getArgs())
                .map(arg -> arg != null ? arg.toString() : "null")
                .collect(Collectors.joining(", "));

        System.out.println(">>> [" + serviceName + "] " + methodName + " called with arguments: " + args);
    }
}
