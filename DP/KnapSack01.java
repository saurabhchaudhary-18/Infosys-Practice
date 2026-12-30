import java.util.*;
public class KnapSack01 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] val = new int[n];
        int[] wt = new int[n];
        for(int i=0; i<n; i++){
            val[i] = input.nextInt();
        }
        for(int i=0; i<n; i++){
            wt[i] = input.nextInt();
        }
        int w = input.nextInt();
        int[][] dp = new int[n+1][w+1];
        for(int i=1; i<=n; i++){
            for(int j=1; j<=w; j++){
                if(wt[i-1]<=j){
                    dp[i][j] = Math.max(val[i-1]+dp[i-1][j-wt[i-1]],dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        System.out.print(dp[n][w]);
    }
}
