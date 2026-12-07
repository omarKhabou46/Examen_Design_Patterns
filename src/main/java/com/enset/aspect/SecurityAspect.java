package com.enset.aspect;

import com.enset.SecurityContext;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class SecurityAspect {

    private final SecurityContext securityContext = new SecurityContext("user", "password", new String[]{"USER"});

    @Pointcut("execution(void com.enset.entity.Expedition.expedier(..)) || execution(void com.enset.entity.Expedition.confirmerLivraison(..))")
    public void pc() {}

    @Around("pc()")
    public Object handeSecuirty(JoinPoint jp, ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("method : " + jp.getSignature());
        System.out.println("expedier et confirmer");
        System.out.println(securityContext.getUser());
        if (securityContext.hasRoleAgent()) {
            Object proceed = proceedingJoinPoint.proceed();
            return proceed;
        }
        throw new RuntimeException("not authorize");
    }
}
