package com.boda.xy;

import java.util.Scanner;

public class gcdDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入第一个整数：");
        int a = sc.nextInt();
        System.out.print("请输入第二个整数：");
        int b = sc.nextInt();
        int gcd=1;
//        int k=2;
//        while ((k<=a) && (k<=b)) {
//            if(a%k==0 && b%k==0) {
//                gcd = k;
//            }
//            k++;
//        }
        while(b != 0){
            int temp=a % b;
            a=b;
            b=temp;
        }
        gcd=a;
        System.out.println(a + "和" + b + "的最大公约数：" + gcd);
    }
}
