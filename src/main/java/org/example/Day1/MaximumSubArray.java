package org.example.Day1;

public class MaximumSubArray {
    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};

        //Using sliding window
        int j=0;
        int maxSum = Integer.MIN_VALUE;
        int sum = nums[0];

        for(int i=0;i<nums.length;i++) {
            if(sum > maxSum) {
                maxSum = sum;
            }

            sum = sum + nums[i];

            if(sum < maxSum) {

            }
        }
    }
}
