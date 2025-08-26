package com.eshopping.CartService.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CartServiceLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(CartServiceLoggingAspect.class);

    // Log before any public method in service layer
    @Before("execution(* com.eshopping.CartService.service.CartServiceImpl.*(..))")
    public void logBeforeMethod(JoinPoint joinPoint) {
        logger.info("👉 Entering method: {} with arguments = {}", joinPoint.getSignature(), joinPoint.getArgs());
    }

    // Log after successful execution
    @AfterReturning(pointcut = "execution(* com.eshopping.CartService.service.CartServiceImpl.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        logger.info("✅ Method {} executed successfully. Returned: {}", joinPoint.getSignature(), result);
    }

    // Log after throwing an exception
    @AfterThrowing(pointcut = "execution(* com.eshopping.CartService.service.CartServiceImpl.*(..))", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        logger.error("❌ Exception in method: {} | Exception: {}", joinPoint.getSignature(), ex.getMessage(), ex);
    }

    // Optional: Log method execution time
    @Around("execution(* com.eshopping.CartService.service.CartServiceImpl.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        logger.info("⏱️ Starting method: {}", joinPoint.getSignature());
        Object proceed = joinPoint.proceed();
        long duration = System.currentTimeMillis() - start;
        logger.info("⏱️ Completed method: {} in {} ms", joinPoint.getSignature(), duration);
        return proceed;
    }
}
