package LabPrograms;

import java.util.Scanner;
public class Lab7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the numerator :");
        int numerator=sc.nextInt();

        System.out.println("Ente the denominator :");
        int denominator=sc.nextInt();

        try{
            int result=numerator/denominator;
            System.out.println("Result :"+result);
        }catch(ArithmeticException e){
            System.out.println("Error : Cannot divide by Zero ");
        }
      sc.close();
    }
}
