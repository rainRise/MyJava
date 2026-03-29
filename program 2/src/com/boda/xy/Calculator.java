package com.boda.xy;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 10 + (int) (Math.random() * 90);
        int num2 = 10 + (int) (Math.random() * 90);
        int operator=(int) (Math.random() * 2);
        int result;
        if(operator==0){
            result = num1 + num2;
            System.out.println(num1 + " + " + num2 + " = " );
        }
        else {
            result = num1 - num2;
            System.out.println(num1 + " - " + num2 + " = " );
        }
        int ans = sc.nextByte();
        if(ans == result){
            System.out.println("恭喜你，回答正确！");
        }
        else {
            System.out.println("对不起，回答错误！");
        }
    }
}
