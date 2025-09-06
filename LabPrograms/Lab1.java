package LabPrograms;

public class Lab1 {
        public static void main(String[] args) {
        int num = 1;
        while (num <= 10) {
        int factorial = 1;
        int i = num;
        while (i > 0) {
        factorial *= i;
        i--;
        }
        System.out.println("Factorial of " + num + " = " + factorial);
        num++;       
}
}
}
