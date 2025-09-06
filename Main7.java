public class Main7 {
    public static void main(String[] args) {
        String[] grades={"A","B","C"};
        String[] studentInGrade={"Stu1","Stu2","Stu3"};
        for(String grade:grades){
            System.out.println("Entering :"+grade);
            for(String student:studentInGrade){
                System.out.println("Students:"+student);
            }
        }
    } 
}
