import java.util.HashMap;
import java.util.Map;

/**
 * Maximumsum
 */
class Maximumsum {

    public static long maximumsumsubarrays(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();

        long windowSum = 0;
        long maxSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        if (freq.size() == k) {
            maxSum = windowSum;
        }

        for (int right = k; right < nums.length; right++) {

            int left = right - k;

            windowSum -= nums[left];

            freq.put(nums[left], freq.get(nums[left]) - 1);
            if (freq.get(nums[left]) == 0) {
                freq.remove(nums[left]);
            }

            windowSum += nums[right];
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);

            if (freq.size() == k) {
                maxSum = Math.max(maxSum, windowSum);
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        long rees = maximumsumsubarrays(new int[] { 1, 5, 4, 2 }, 3);
        System.out.println(rees);
    }
}