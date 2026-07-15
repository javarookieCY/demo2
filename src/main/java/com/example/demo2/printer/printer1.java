package com.example.demo2.printer;

import org.springframework.stereotype.Component;

@Component
public class printer1 implements printer {

    static int count = 0;

    @Override
    public void print() {
        count++;
        System.out.println("printer1 : " + count);
    }
}