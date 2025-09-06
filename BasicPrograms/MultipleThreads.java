package BasicPrograms;

class NaturalNumbers extends Thread{
    public void run(){
        for(int i=0;i<=100;i++){
            System.out.println("Natural Number:"+i);
        }
    }
}
class EvenNumbers extends Thread{
    public void run(){
        for(int i=2;i<=100;i+=2){
            System.out.println("Even Numbers are:"+i);
        }
    }
}
class OddNumbers extends Thread{
    public void run(){
        for(int i=1;i<=99;i+=2){
            System.out.println("Odd Numbers are:"+i);
        }
    }
}
public class MultipleThreads {
 public static void main(String[] args) {
    System.out.println("Multiple Threads:");
    Thread obj1=new NaturalNumbers();
    Thread obj2=new EvenNumbers();
    Thread obj3=new OddNumbers();
    obj1.start();
    obj2.start();
    obj3.start();
 }   
}
