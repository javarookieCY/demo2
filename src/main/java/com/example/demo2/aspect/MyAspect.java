package com.example.demo2.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo2.printer.printer;

@Aspect
@Component
public class MyAspect {

    @Autowired
    printer printer;

    @Before("execution(* com.example.demo2.student.Student.*(..))")
    public void print() {
        printer.print();
    }
}
