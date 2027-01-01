package com.sk.spring.aspect;

import org.aopalliance.intercept.Joinpoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AccountAspect {
	// *- Account class all methods
	@Before("allmethodpointcut()")
	public void beforeexecution() {
		System.out.println("do u want to do something?");
	}
	@After("allmethodpointcut()")
    public void afterexecution() {
    	System.out.println("Hurray operation executed");
    }
	//..= signify 
	//using ProceedingJoinpoint not Joinpoint
	@Around("execution(* com.sk.spring.entity.Account.withdraw*())")
	public void advice(ProceedingJoinPoint joinpoint) throws Throwable {
		System.out.println("Account method is going to execute");
		Object obj= joinpoint.proceed();
		joinpoint.getArgs();
		System.out.println("Account method is successfully executed");

	}
	
	
	@Around("execution(* com.sk.spring.entity.Account.set*(..))")
	public Object advice1(ProceedingJoinPoint joinpoint) throws Throwable {
		System.out.println("Account setter is going to execute");
		Object[] args =joinpoint.getArgs();
		Object obj= joinpoint.proceed(args);
		System.out.println("Account setting is done successfully");
		return obj; 
	}
	
	@Pointcut("execution(* com.sk.spring.entity.Account.*())")
	public void allmethodpointcut() {
		
	}
}
