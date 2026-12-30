/*Given an integer array nums[], find the maximum product that can be achieved from any non-empty 
subset of the array. 
A subset of an array is a set that can be formed by removing zero or more elements without changing 
the order of remaining elements. The product of a subset is the multiplication of all its elements. 
Input Format: 
• The first line contains an integer N — the number of elements in the array. 
• The second line contains N space-separated integers representing the array elements. 
Output Format: 
• Print a single integer — the maximum product of any non-empty subset. For example, 
Case#1: 
Input: 
7 -6 4 -5 8 -10 0 8 
Output: 15360 */

import java.util.Scanner;

public class MaximumProductSubset {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = input.nextInt();
        }
        int negCount = 0;
        int posCount = 0;
        long pro = 1;
        int max = Integer.MIN_VALUE;
        for(int x : arr){
            if(x>0){
                pro = pro *x;
                posCount++;
            } else if(x<0){
                pro = pro*x;
                negCount++;
                max = Math.max(max,0);
            }

        }  
        if(negCount%2!=0){
            pro = pro/max;
        }
        if(posCount==0&&negCount==1){
            System.out.println(0);
        }
        if(posCount==0 && negCount==0){
            System.out.println(0);
        }
        System.out.println(pro);
    }
}
