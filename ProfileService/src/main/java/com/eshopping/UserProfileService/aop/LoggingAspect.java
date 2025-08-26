//package com.eshopping.UserProfileService.aop;
//
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.annotation.*;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Component;
//
//@Aspect
//@Component
//public class LoggingAspect {
//    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
//
//    @Before("execution(* com.eshopping.UserProfileService..*(..))")
//    public void logBeforeMethod(JoinPoint joinPoint) {
//        logger.info("🔷 Entering method: {} with arguments = {}", joinPoint.getSignature(), joinPoint.getArgs());
//    }
//
//    @AfterReturning(pointcut = "execution(* com.eshopping.UserProfileService..*(..))", returning = "result")
//    public void logAfterReturning(JoinPoint joinPoint, Object result) {
//        logger.info("✅ Method returned: {} => result = {}", joinPoint.getSignature(), result);
//    }
//
//    @AfterThrowing(pointcut = "execution(* com.eshopping.UserProfileService..*(..))", throwing = "ex")
//    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
//        logger.error("❌ Exception in method: {} => {}", joinPoint.getSignature(), ex.getMessage(), ex);
//    }
//
//    @After("execution(* com.eshopping.UserProfileService..*(..))")
//    public void logAfterMethod(JoinPoint joinPoint) {
//        logger.info("🔚 Exiting method: {}", joinPoint.getSignature());
//    }
//}
