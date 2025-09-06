package LabPrograms;

import java.util.Scanner;
public class Lab3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a text :");
        String text= sc.nextLine();

        int characters = text.length();
        int words = text.split(" ").length;
        int sentences = text.split("[.!?]").length;

        System.out.println("Number of characters :"+characters);
        System.out.println("Number of words :"+words);
        System.out.println("No of Sentences"+sentences);

        sc.close();
    }
}
