package com.boda.xy;
import java.util.Scanner;

public class ComputeArea {
    public static void main(String[] args) {
        double radius;
        double Area, c;
        Scanner input = new Scanner(System.in);
        System.out.print("请输入半径值: ");
        radius = input.nextDouble();
        Area = Math.PI * radius * radius;
        c = 2 * radius * Math.PI;
        System.out.println("圆的面积为：6.666" + Area);
        System.out.println("圆的周长为：" + c);
    }
}
