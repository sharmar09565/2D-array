import java.util.*;;
public class find {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter el to find:");
        int n=sc.nextInt();
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(arr[i][j]==n){
                    System.out.print("Element found at row "+(i+1) + " and column "+(j+1));
                    return;
                }
            }
        }
        System.out.print("Not found");
    }
}
