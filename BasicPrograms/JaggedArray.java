package BasicPrograms;

public class JaggedArray {
    public static void main(String[] args) {
        //initializing jaggedarray
        int[][] jaggedArray=new int[3][];
        //declaring different lengths of java
        jaggedArray[0]=new int[3];//first row has 3 columns
        jaggedArray[1]=new int[2];//second row has 2 columns
        jaggedArray[2]=new int[3];//third row has 3 columns

        //assigning values
        jaggedArray[0][0]=1;
        jaggedArray[1][1]=2;
        jaggedArray[2][1]=3;

        for(int i=0;i<jaggedArray.length;i++){
            for(int j=0;j<jaggedArray[i].length;j++){
                System.out.println("Jagged Array:"+jaggedArray[i][j]);
            }
            System.out.println();
        }
    }
}
