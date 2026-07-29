package sumofArrK;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public static int subarraySum(int[] nums, int k) {
    Map<Integer, Integer> map = new HashMap<>();
    map.put(0,1);
    int prefixSum =0;
    int count =0;

    for (int num:nums){
        prefixSum+=num;

        if(map.containsKey(prefixSum-k)){
            count+=map.get(prefixSum-k);
        }

        map.put(prefixSum, map.getOrDefault(prefixSum, 0)+1);
    }
    return count;
    }
    public static void main(String[] args) {
        int totcount=subarraySum(new int[]{1,2,1,2},3);
        System.out.println(totcount);
    }


}
