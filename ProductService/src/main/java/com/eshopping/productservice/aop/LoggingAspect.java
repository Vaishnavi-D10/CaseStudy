package com.eshopping.productservice.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    // Log before every method in controller and service packages
    @Pointcut("execution(* com.eshopping.productservice.resource..*(..)) || execution(* com.eshopping.productservice.service..*(..))")
    public void loggableMethods() {}

    @Before("loggableMethods()")
    public void logBefore(JoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        logger.info("🔷 Entering method: {}.{} with arguments = {}",
                signature.getDeclaringType().getSimpleName(),
                signature.getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "loggableMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        logger.info("✅ Method returned: {}.{} => result = {}",
                signature.getDeclaringType().getSimpleName(),
                signature.getName(),
                result);
    }

    @AfterThrowing(pointcut = "loggableMethods()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        logger.error("❌ Exception in method: {}.{} => message = {}",
                signature.getDeclaringType().getSimpleName(),
                signature.getName(),
                ex.getMessage());
    }

    @After("loggableMethods()")
    public void logAfterFinally(JoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        logger.info("🔚 Exiting method: {}.{}",
                signature.getDeclaringType().getSimpleName(),
                signature.getName());
    }
}
