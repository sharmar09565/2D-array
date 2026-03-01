// Stair case search id the optimized code to search an el in 2D array. We can start searching from top-right corner or bottom-left corner

// Complexity of this search is O(m+n)   if(m>>n) then O(m) and if(n>>m) then O(n)

import java.util.*;
public class stairCaseSearch {
    
    public static void find(int arr[][]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter el to find:");
        int n = sc.nextInt();

        int row = 0;
        int col = arr[0].length-1;

        while(row<arr.length && col>=0){
            if(n<arr[row][col]){
                col--;
            }
            else if(n>arr[row][col]){
                row++;
            }
            else{
                System.out.print("El found at row "+(row+1)+" and col "+(col+1));
                return;
            }
        }
        System.out.print("Not found");
    }

    
    public static void main(String args[]){
        int matrix[][] = {{1,2,3,4},
                          {5,6,7,8},
                          {9,10,11,12},
                          {13,14,15,16}};
        find(matrix);
    }
}
