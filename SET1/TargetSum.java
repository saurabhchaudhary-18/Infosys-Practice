import java.util.*;
public class TargetSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = input.nextInt();
        }
        int target = input.nextInt();
        int sum = 0;
        for(int x : arr){
            sum = sum + x;
        }
        if((sum+target)<0 || (sum+target)%2!=0){
            System.out.println(0);
            return;
        }
        System.out.print(knapsack(arr, sum, n));
    }
    public static int knapsack(int[] arr, int sum, int n){
        int[][] dp = new int[n+1][sum+1];
        for(int i=1; i<=n; i++){
            for(int j=0; j<=sum; j++){
                if(arr[i-1]<=j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] + dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
}
