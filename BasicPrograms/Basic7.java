package BasicPrograms;

public class Basic7 {

     public static void swapNumbersUsingXOROperations(int m,int n){
      m=m^n;
      n=m^n;
      m=m^n;
      System.out.println("Value of M is :"+m+",N is :"+n);
    }
    public static void main(String[] args) {
        int m=9,n=5;
        swapNumbersUsingXOROperations(m, n);
    }
}
