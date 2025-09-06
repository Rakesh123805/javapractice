public class Swap {
    public static void main(String[] args) {
        int a=10;
        int b=8;
        System.out.println("Befor Swapping A is"+a+",B Is"+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After Swapping:"+a+","+b);
    }
}
