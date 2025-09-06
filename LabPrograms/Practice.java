package LabPrograms;

import java.util.Scanner;

public class Practice {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();
        int count=0;
        if(num>0){
        for(int i=1;i<=num;i++){
         if(num%i==0){
            count++;
         }
        }
        }
        if(count==3){
        System.out.println("Num has three divisors"+count);
        }else{
        System.out.println("It doestnt have 3 divisors:");
        }
        sc.close();
    }
    }
