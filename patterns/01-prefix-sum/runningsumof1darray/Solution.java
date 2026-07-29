package runningsumof1darray;

import java.util.Arrays;

class Solution {

    public static int[] sumOf1dArray(int [] arr){
        int[] prefixSum = new int[arr.length];
        prefixSum[0] = arr[0];
        for (int i=1;i<prefixSum.length;i++){
            prefixSum[i] = prefixSum[i-1]+arr[i];
        }
        return prefixSum;

    }

    public static void main(String[] args){
        int [] nums = new int[]{1,2,3,4};
        System.out.println(Arrays.toString(sumOf1dArray(nums)));
    }


}
