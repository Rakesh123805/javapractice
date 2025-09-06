package LabPrograms;

public class Lab2 {
    public static void main(String[] args) {
    int[] scores={85,92,78,64,55,89,73,94};
    for(int i=0;i<scores.length;i++){
        char grade=calculateGrade(scores[i]);
        System.out.println("Student"+(i+1)+"Scored"+scores[i]+":Grade"+grade);
    }
    }
    public static char calculateGrade(int score){
        if(score >= 90){
            return 'A';
        }else if(score >= 80){
            return 'B';
        }else if(score >=70){
            return 'C';
        }else if(score >=60){
            return 'D';
        }else{
            return 'F';
        }
    }
}
