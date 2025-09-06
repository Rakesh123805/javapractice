package LabPrograms;

public class Practice1 {

    public static int countDigits(int n){
        int sum=0;
        while(n > 0){
        int lastDigit=n%10;
        sum=sum+lastDigit;
        n= n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(countDigits(4256));
    }
}
