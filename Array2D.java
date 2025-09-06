public class Array2D {
    public static void main(String[] args) {
        int[][] my2Darray={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        for(int i=0;i<my2Darray.length;i++){
            for(int j=0;j<my2Darray[i].length;j++){
                System.out.println(my2Darray[i][j] +" ");
            }
            System.out.println();
        }
    }
}
