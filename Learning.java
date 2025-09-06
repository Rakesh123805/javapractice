public class Learning {
    public void addTwoNumbers(int a,int b){
        int sum=a+b;
        System.out.println("Sum of two numbers is:"+sum);
    }
    public void addTwoNumbers(int a,int b,int c){
        int sum=a+b+c;
        System.out.println("Sum of three numbers is:"+sum);
    }
    public int multiplyNumbers(int a,int b){
      int result=a*b;
      System.out.println("Multiple of two numbers is");
      return result;
    }
    public static void main(String[] args) {
        Learning rock=new Learning();
        rock.addTwoNumbers(20, 40);
        rock.addTwoNumbers(20, 30, 40);
        System.out.println(rock.multiplyNumbers(20, 30));
    }
}
