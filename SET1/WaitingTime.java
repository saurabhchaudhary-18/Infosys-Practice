/*Given an array where each element indicates the time required by a customer at a ticket counter, 
and only one customer can be served at a time in sequence, determine the minimum total waiting 
time achievable by scheduling the customers optimally 
Input Format: 
A single line of space-separated integers, where each integer denotes the time required by a 
customer. 
Output Format: 
A single integer representing the minimum total waiting time. Case#1 
Input: 
3 2 1 2 6 
Output: 
17 
 */

import java.util.*;

public class WaitingTime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = input.nextInt();
        }
        int wait = 0;
        int totalWait = 0;
        Arrays.sort(arr);
        for(int x : arr){
            totalWait += wait;
            wait +=x;
        }
        System.out.println(totalWait);
    }
}
