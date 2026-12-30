import java.util.*;
public class SubsetSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = input.nextInt();
        }
        int target = input.nextInt();
        int  sum = 0;
        for(int x : arr){
            sum = sum + x;
        }
        System.out.println(knapsack(arr,sum,n));
    }
    public static boolean knapsack(int[] arr, int sum, int n){
        if(sum%2!=0){
            return false;
        }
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
        dp[0][0] = true;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=sum; j++){
                if(arr[i-1]<=j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] || dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
}
