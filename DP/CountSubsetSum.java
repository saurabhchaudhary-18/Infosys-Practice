import java.util.*;
public class CountSubsetSum {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = input.nextInt();
        }
        int sum = input.nextInt();
        //[28, 4, 3, 27, 0, 24, 26]
        System.out.println(CountSubset(arr,sum));
    }
    public static int CountSubset(int[] arr, int sum){
        int n = arr.length;
        int[][] dp = new int[n+1][sum+1];
        for(int i=0; i<dp.length; i++){
            dp[i][0] = 1;
        }
        for(int i=0; i<dp[0].length; i++){
            dp[0][i] = 0;
        }
        dp[0][0] = 1;
        for(int i=1; i<dp.length; i++){
            for(int j=0; j<dp[i].length; j++){
                if(arr[i-1]<=j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] + dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
    public static boolean subsetSum(int[] arr, int sum){
        int n = arr.length;

        boolean[][] dp = new boolean[n+1][sum+1];
        for(int i=0; i<dp.length; i++){
            dp[i][0] = true;
        }
        for(int j=0; j<dp[0].length; j++){
            dp[0][j] = false;
        }
        dp[0][0] = true;
        for(int i=1; i<dp.length; i++){
            for(int j=1; j<dp[i].length; j++){
                if(arr[i-1]<=j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] || dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
        return dp[n][sum];
    }
}
