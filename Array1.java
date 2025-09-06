public class Array1 {
    public static void main(String[] args) {
        int[][] my2DArray={
            {1,2,3},
            {2,4},
            {5,6,7}
        };
        for(int[] row: my2DArray){
            for(int element:row){
             System.out.println("Array Elements are: "+element);
            }
        }
    }
}
