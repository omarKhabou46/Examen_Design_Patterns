//package com.enset.aspect;
//
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.annotation.*;
//
//import java.util.logging.Logger;
//
////@Aspect
//public class LogAspect {
//    private  final Logger logger = Logger.getLogger(LogAspect.class.getName());
//
//    @Pointcut("execution(* *..*(..))")
//    public void pc() {}
//
//    @Before("pc()")
//    public void handleLogAspect(JoinPoint jp) {
//        logger.info("log before every methode : " + jp.getSignature());
//    }
//
//    @AfterReturning(pointcut = "pc()", returning = "result")
//    public void handleAfterReturning(JoinPoint jp, Object result) {
//        logger.info(jp.getSignature() + " return : " + result);
//    }
//
//    @AfterThrowing(pointcut = "pc()", throwing = "exception")
//    public void handleAfterReturning(JoinPoint jp, Exception exception) {
//        logger.info(jp.getSignature() + " return : " + exception.getMessage());
//    }
//
//}
