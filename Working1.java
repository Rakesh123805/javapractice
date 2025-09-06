public class Working1 {
    public static String ternaryFind(String value){
        String weather = "Hot";
        String outfit = (weather.equals(value))?"True":"False";
        System.out.println("Rock!");
        return outfit;
    }
    public static void main(String[] args) {
        System.out.println(ternaryFind("HOT"));
    }
}
