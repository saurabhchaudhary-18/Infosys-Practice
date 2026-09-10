/*. In the valley of Numatia, a young adventurer named Lina set out to climb the Mountain of Numbers. The 
mountain wasn't made of rocks—it was made of stepping stones, each marked with a number. Some were 
tall, some small, all laid out in a straight path. 
But there was a rule: 
Lina could only step forward, and only onto a stone with a higher number than the one she was currently on. 
She couldn’t go back or jump sideways. Her goal was to climb using the longest increasing path possible. 
One day, the mountain path looked like this: 
[3, 10, 2, 1, 20] 
Lina began her journey.She stepped on 3, then jumped to 10, skipped 2 and 1 (they were too low), and 
finally reached 20. 
So her path was: [3, 10, 20] 
That made 3 steps—a pretty good climb! 
Another day, the path looked like: 
[50, 3, 10, 7, 40, 80] 
Lina’s clever choice this time: [3, 10, 40, 80] 
Examples:   
Input:  [10, 20, 3, 40] 
Output : 10 20 40 
Explanation: The length of path is 3 and the */

import java.util.*;
public class MountainAdventure {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int  n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = input.nextInt();
        }
        int[] dp = new int[n];
        int[] flag = new int[n];
        Arrays.fill(dp,1);
        Arrays.fill(flag,-1);
        int max = 1;
        int last = 0;
        for(int i=0; i<n; i++){
            for(int j=0; j<i; j++){
                if(arr[j]<arr[i] && dp[j]+1 > dp[i]){
                    dp[i] = dp[j]+1;
                    flag[i] = j;
                }
            }
            if(dp[i]>max){
                max = dp[i];
                last = i;
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
        while(last!=-1){
            result.add(arr[last]);
            last = flag[last];
        }
        Collections.reverse(result);
        System.out.println(result);
    }
}
