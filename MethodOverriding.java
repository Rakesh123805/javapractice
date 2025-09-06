class Animal{
    void sound(){
        System.out.println("Animal Barking!");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog Barking!");
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
     Animal animal=new Animal();
     Animal dog=new Dog();
     animal.sound();
     dog.sound();
    }
}
