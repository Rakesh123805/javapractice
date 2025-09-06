package LabPrograms;

import java.util.Scanner;
public class Lab4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("\nMenu");
            System.out.println("1.Calculate Area and circumference of circle");
            System.out.println("2.check if a number is prime or not");
            System.out.println("Exit");
            System.out.println("Enter your choice");
            choice=sc.nextInt();

            if(choice == 1){
                System.out.println("Enter the radius");
                double radius=sc.nextDouble();
                double area=Math.PI*radius*radius;
                double circumference=2*Math.PI*radius;
                System.out.println("Area :"+area);
                System.out.println("circumference :"+circumference);
            }
            else if(choice==2){
                System.out.println("Enter a number :");
                int number=sc.nextInt();
                boolean isPrime=true;
                if(number < 1){
                    isPrime=false;
                }else{
                    for(int i=2;i<=number/2;i++){
                        if(number%i==0){
                            isPrime=false;
                            break;
                        }
                    }
                }
                if(isPrime){
                    System.out.println(number+"is  prime number");
                }else{
                    System.out.println(number+"it is not a prime number");
                }
            }
            else{
                System.out.println("Program Exit!");
            }
        }while(choice != 3);
        sc.close();
}
}
