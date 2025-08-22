package org.example.Day1;


//You are given an integer array nums. You are initially positioned at the array's first index,
// and each element in the array represents your maximum jump length at that position.


       // Return true if you can reach the last index, or false otherwise.
//Example:


        //Input: nums = [2,3,1,1,4]
       // Output: tru


public class FindProblem {
    public static void main(String[] args) {

        int[] nums = {2,3,5,1,4};
        boolean result = isJumpsPossible(nums, 0, 0);
        System.out.println(result);

    }

    static boolean isJumpsPossible(int[] nums, int jumps, int i) {

        //final index 4 - nums.length - 1

        if(jumps > nums.length) {
            return false;
        }

        while(i < nums.length) {
            //value no of possible ways to jump
            int possible_next_index = -1;
            for(int j=1;j<nums[i];j++) {

                if(nums[i+j] == 0) {
                    continue;
                }
                   if(isJumpsPossible(nums, nums[i+j], j)) {
                       possible_next_index = j;
                       break;
                   }
            }

            i = possible_next_index;
        }

        return true;
    }

}
