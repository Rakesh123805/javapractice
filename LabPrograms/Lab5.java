package LabPrograms;



interface Rectangle{
    void rectangleArea(double length,double height);
}
interface Triangle{
    void triangleArea(double base,double height);
}
class SimpleAreaCalculator implements Rectangle,Triangle{
    public void rectangleArea(double length,double breadth){
     double area=length*breadth;
     System.out.println("Area of rectangle"+area);
    }
    public void triangleArea(double base,double height){
        double area=0.5*base*height;
        System.out.println("Area of Triangle"+area);
    }
}
public class Lab5 {
    public static void main(String[] args) {
        SimpleAreaCalculator cal=new SimpleAreaCalculator();
        cal.rectangleArea(5, 3);
        cal.triangleArea(6, 4);
    }
}
