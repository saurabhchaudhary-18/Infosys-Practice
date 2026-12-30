/*In the bustling village of NutriVille, Chef Nia was famous for preparing perfectly balanced meals. One day, 
she received a royal request: 
“Prepare a meal divided into two plates, each with the same total nutritional value, using only the 
ingredients from this basket.” 
She wondered:“Can I divide these into two groups so that each group adds up to the same total nutrient 
value?”  
Chef Nia opened the basket and found ingredients with different nutrient points: 
[3, 1, 5, 9, 12]---(12+3),(1+5+9) 
Examples:  
Input: arr[] = [1, 5, 11, 5] 
Output: true  
Explanation: The array can be partitioned as [1, 5, 5] and [11] 
Input: arr[] = [1, 5, 3] 
Output: false 
Explanation: The array cannot be partitioned into equal sum sets.  */

import java.util.*;
public class FoodPartition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = input.nextInt();
        }
        System.out.println(possible(arr));
    }
    public static boolean possible(int[] arr){
        int total = 0;
        for(int  x: arr){
            total +=x;
        }
        if(total%2==1){
            return false;
        }
        int target = total/2;;
        boolean[] dp = new boolean[target+1];
        dp[0] = true;
        for(int x : arr){
            for(int i=target; i>=x; i--){
                if(dp[i]==true || dp[i-x]==true){
                    dp[i] = true;
                }
            }
        }
        return dp[target];
    }
}
