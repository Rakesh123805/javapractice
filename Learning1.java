public class Learning1 {

    public void orderPizza(String type){
        System.out.println("Type of pizza is" +type);
    }
    public void orderPizza(String type,String size){
        System.out.println("Type of pizza is" +type+ ",and size of pizza is:" +size);
    }
    public void orderPizza(String type,String size,String extraTopping){
        System.out.println("Type is:" +type+ ", Size is :" +size+ ",ExtraTopping is:" +extraTopping);
    }
    public static void main(String[] args) {
        Learning1 obj=new Learning1();
        System.out.println("Types of pizza and size!");
        obj.orderPizza("Small");
        obj.orderPizza("Medium", "5inch");
        obj.orderPizza("Large", "25inch", "need some ketchups");
    }
}
