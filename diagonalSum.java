public class diagonalSum {
    public static void diagonalSum(int arr[][]){
        int sum = 0;
        // for(int i=0;i<arr.length;i++){          // O(n^2)
        //     for(int j=0;j<arr[0].length;j++){
        //         if(i==j){
        //             sum+=arr[i][j];
        //         }
        //         else if(i+j==arr.length-1){
        //             if(i!=j){
        //                 sum+=arr[i][j];
        //             }
        //         }
        //     }
        // }

        for(int i=0;i<arr.length;i++){      // O(n)
            sum+=arr[i][i];     // for same row and same column
            if(i!=i){           // for i+j=arr.length-1
                sum+=arr[i][arr.length-i-1];   // from above j=arr.length-1-i
            }
        }
        System.out.print(sum);
    }
    public static void main(String args[]){
        int matrix[][] = {{1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,16}};
        int arr[][] = {{1,2,3},
                    {4,5,6},
                    {7,8,9}};
        diagonalSum(arr);
    }
}
