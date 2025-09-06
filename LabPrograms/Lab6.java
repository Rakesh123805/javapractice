package LabPrograms;

public class Lab6 {
    public double value;
     public Lab6(){
      value = 0;
    }
    public Lab6(double intialValue){
        value=intialValue;
    }
    public double add(double a,double b){
        return a+b;
    }
    public double add(double a,double b,double c){
        return a+b+c;
    }
    public void showValue(){
        System.out.println("Value is :"+value);
    }
    public static void main(String[] args) {
        Lab6 cal=new Lab6();
        Lab6 cal1=new Lab6(10.0);
        cal.showValue();
        cal1.showValue();
        System.out.println("Add of two numbers :"+cal.add(10, 20));
        System.out.println("Add of three numbers :"+cal.add(10, 20, 30));
    }
}
