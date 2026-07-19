package com.j.controller;


public class TestController {
    public static void main(String[] args) {
        for (int i = 1; i <10 ; i++) {
            System.out.println();
            for (int j=1; j<=i; j++) {
                System.out.print(" "+i*j+" ");
            }
        }
    }
}
