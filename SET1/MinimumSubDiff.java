import java.util.*;
public class MinimumSubDiff {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = input.nextInt();
        }
        int sum = 0;
        for(int x : arr){
            sum = sum +x;
        }
        boolean[] vector = subset(arr,sum,arr.length);
        int min = Integer.MAX_VALUE;
        for(int i=0; i<sum/2; i++){
            int temp = sum-(2*i);
            if(vector[i] && min>temp){
                min = temp;
            }
            //System.out.print(vector[i]+" ");
        }
        System.out.print(min);
        //[684, 524, 743, 844, 66, 276, 40, 887, 564]
    }
    public static boolean[] subset(int[] arr, int sum, int n){
        boolean[][] dp = new boolean[n+1][sum+1];
        for(int i=0; i<=n; i++){
            for(int j=0; j<=sum; j++){
                if(i==0){
                    dp[i][j] = false;
                }
                if(j==0){
                    dp[i][j] = true;
                }
            }
        }
        for(int i=1; i<=n; i++){
            for(int j=1; j<=sum; j++){
                if(arr[i-1]<=j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] || dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[dp.length-1];
    }
}
