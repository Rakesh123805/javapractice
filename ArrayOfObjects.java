class Student{
    String name;
    int age;
    public Student(String name,int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println("Name is : " +name+ ",Age is : "+age);
    }
}
public class ArrayOfObjects {
    public static void main(String[] args) {
     Student[] students=new Student[3];
     students[0]=new Student("Rakesh", 22);
     students[1]=new Student("Siddu", 19);
     students[2]=new Student("Sagar", 21);
     for(Student student:students){
        student.display();
     }       
    }
}
