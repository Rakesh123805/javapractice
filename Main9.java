public class Main9 {
    public static void main(String[] args) {
        String[] books={"Chapter1","Chapter2","Chapter3","Chapter4","Chapter5"};
        String chapterToFind="Chapter3";
        for(String chapter:books){
            if(chapter.equals(chapterToFind)){
                System.out.println("Found:"+(chapterToFind));
                break;
            }
        System.out.println("Flipping Through:"+chapter);
        }
    }
    
}
