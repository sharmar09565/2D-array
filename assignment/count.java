package assignment;

public class count {
    public static void countEl(int arr[][]){
        int c = 0;

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]==7){
                    c++;
                }
            }
        }
        System.out.print(c);
    }
    public static void main(String args[]){
        int matrix[][] = {{5,6,7},
                        {8,7,6},
                        {7,7,2}};
        countEl(matrix);
    }
}
