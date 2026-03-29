package com.boda.xy;

public class PrimeNumber {
    public static void main(String[] args) {
        int count=0;
        int num=2;
        boolean judge;
        while (count<50)
        {
            judge=true;
            for(int i=2;i<num;i++) {  //i<=Math.sqrt(num)
                if (num%i==0)
                {
                    judge=false;
                    break;
                }
            }
            if(judge)
            {
                count++;
                if(count%10==0)
                {
                    //System.out.println(num + " ");
                    System.out.printf("%3d\n", num);
                }
                else System.out.printf("%3d ", num);
                    //System.out.print(num + " ");
            }
            num++;
        }
    }
}
