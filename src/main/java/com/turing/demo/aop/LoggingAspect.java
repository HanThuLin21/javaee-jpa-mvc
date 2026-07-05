package com.turing.demo.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.annotation.Configuration;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Aspect
@Slf4j
public class LoggingAspect {

//	@Before("execution(* com.turing.demo.controller.*.*(..))")
//	public void logBefore(JoinPoint joinPoint) {
//		System.out.println("Aspect Before "+ joinPoint.toString());
//	}
//	
//	@After("execution(* com.turing.demo.controller.*.*(..))")
//	public void logAfter(JoinPoint joinPoint) {
//		System.out.println("Aspect After "+ joinPoint.toString());
//	}
//	
//	@Around("execution(* com.turing.demo.service.impl.*.*(..))")
//	public Object doBasicProfiling(ProceedingJoinPoint pjp) throws Throwable {
//		System.out.println("In Aspect @Around before " + pjp.toString());
//		
//		for(Object param: pjp.getArgs()) {
//			System.out.println("Parameter " + param);
//		}
//		System.err.println("Proxy "+pjp.getThis());
//		System.err.println("Target "+pjp.getTarget());
//		System.err.println("Signature name "+pjp.getSignature().getName());
//		System.err.println("getDeclaringType "+pjp.getSignature().getDeclaringTypeName());
//		
//		Object retVal = null;
//		retVal = pjp.proceed();
//		
//		System.out.println("In Aspect @Around after "+ pjp.toString() + " return.");
//		return retVal+" Modified";
//	}
}
