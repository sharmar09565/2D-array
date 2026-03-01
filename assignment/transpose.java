package assignment;

public class transpose {
    public static void transposeMatrix(int arr[][]){
        int transposed[][] = new int[arr[0].length][arr.length];
        // int temp;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                transposed[j][i] = arr[i][j];
            }
        }

        for(int i=0;i<transposed.length;i++){
            for(int j=0;j<transposed[0].length;j++){
                System.out.print(transposed[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int matrix[][] = {{5,6},
                        {8,11},
                        {7,14}};
        transposeMatrix(matrix);
    }
}
