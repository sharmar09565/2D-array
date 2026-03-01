public class spiralMatrix {
    public static void spiral(int arr[][]){
        int startRow = 0,startCol = 0;
        int endRow = arr.length-1;
        int endCol = arr[0].length-1;

        while (startCol<=endCol && startRow<=endRow) {  
            //top boundary - row is fixed(top row)
            for(int col=startCol;col<=endCol;col++){    // Equal to sign is used so it can print el in case of odd column and m*n order of matrix
                System.out.print(arr[startRow][col]+" ");
            }
            //right boundary - column is fixed(right col)
            for(int row=startRow+1;row<=endRow;row++){
                if(startCol == endCol){             // element does not repeat
                    break;
                }
                System.out.print(arr[row][endCol]+" ");
            }
            //bottom boundary - row is fixed(bottom row)
            for(int col=endCol-1;col>=startCol;col--){
                if(startRow == endRow){     // element does not repeat
                    break;
                }
                System.out.print(arr[endRow][col]+" ");
            }
            //left boundary - column is fixed(left)
            for(int row=endRow-1;row>=startRow+1;row--){

                System.out.print(arr[row][startCol]+" ");
            }
            startCol++;
            startRow++;
            endCol--;
            endRow--;

        }

    }
    public static void main(String args[]){
        int matrix[][] = {{1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,16}};
        spiral(matrix);
    }
}
