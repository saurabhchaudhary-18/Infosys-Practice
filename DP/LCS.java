import java.util.*;
public class LCS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str = input.nextLine();
        String atr = input.nextLine();
        char[] str1 = str.toCharArray();
        char[] atr1 = atr.toCharArray();
        int max = 0;
        int[][] dp = new int[str1.length+1][atr1.length+1];
        for(int i=1; i<dp.length; i++){
            for(int j=1; j<dp[i].length; j++){
                if(str1[i-1]==atr1[j-1]){
                    dp[i][j] = dp[i-1][j-1]+1;
                } else {
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
                max = Math.max(max,dp[i][j]);
            }
        }
        System.out.println(max);
    }
}
