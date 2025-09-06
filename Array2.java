class Student{
    String name;
    int age;
    float percentage;
    public Student(String name,int age,float percentage){
    this.name=name;
    this.age=age;
    this.percentage=percentage;
    }
    void display(){
        System.out.println("The Details of Students are : Name is : "+name+", Age is :"+age+",Percentage"+percentage);
    }
}
public class Array2 {
    public static void main(String[] args) {
        Student[] student=new Student[3];
        student[0]=new Student("Rakesh", 22, 88.36f);
        student[1]=new Student("Siddu", 20, 89.34f);
        student[2]=new Student("Sagar", 22, 83.33f);
        for(Student stu:student){
            stu.display();
        }
    }
}
