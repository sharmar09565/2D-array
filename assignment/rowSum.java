package assignment;

public class rowSum {
    public static void sumOfRow(int arr[][]){
        int sum=0;
        for(int i=0;i<arr[1].length;i++){
            sum+=arr[1][i];
        }
        System.out.print(sum);
    }
    public static void main(String args[]){
        int matrix[][] = {{5,6,7},
                        {8,7,6},
                        {7,7,2}};
        sumOfRow(matrix);
        
    }
}
