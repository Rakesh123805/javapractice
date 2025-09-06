package BasicPrograms;

import java.util.Scanner;
public class Basic2 {
    public static void main(String[] args) {
        Scanner Scanner=new Scanner(System.in);
        System.out.println("Enter the integer value!");
        int num=Scanner.nextInt();
        System.out.println("Number is:"+num);
        Scanner.close();
    }
}
