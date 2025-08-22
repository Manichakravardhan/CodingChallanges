package org.example.Day1;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] numbers = {2,7,11,15};
        int target  = 9;
        int[] result =  new int[2];

        Map<Integer, Integer> map= new HashMap<>();
        for(int i=0;i<numbers.length;i++) {
            if(map.containsKey(target - numbers[i])) {
                //indices found
                result[0] = i;
                result[1] = map.get(target - numbers[i]);
            } else {
                map.put(numbers[i], i);
            }
        }

        System.out.println(result[0] + " "+ result[1]);
    }
}
