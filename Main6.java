public class Main6 {
    public static void main(String[] args) {
        int energyLevel=100;
        do{
            System.out.println("EnergyLevel:"+(energyLevel));
            energyLevel -= 30;
        }while(energyLevel>0);
    }    
}
