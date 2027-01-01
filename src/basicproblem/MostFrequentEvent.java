package basicproblem;

import java.util.Arrays;

public class MostFrequentEvent {


    static void main() {

//        int[] nums = new int[]{10000};
//
//        int ans = mostFrequentEven(nums);


        int[] nums = new int[]{1_00};

        System.out.println(Arrays.toString(nums));
        int[] ans1 = TopKFrequent(nums);

        // System.out.println(Arrays.toString(ans1));







    }

    private static int[] TopKFrequent(int[] nums) {

        int[] count = new int[100001];
        for (int num : nums) {
            count[num]++;
        }
        int k = 1;
        int[] ans = new int[nums.length];
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] >= k && ans.length <= k) {
                ans[j++] = i;
            }
        }

        return Arrays.copyOf(ans, j);
    }


    public static int mostFrequentEven(int[] nums) {

        int[] count = new int[nums.length + 1];
        boolean found = false;
        for (int num : nums) {
            if (num % 2 == 0) {
                count[num]++;
                found = true;
            }
        }

        int max = Integer.MIN_VALUE;
        int j = 0;
        for (int i = 0; i < count.length; i++) {

            if (count[i] > max) {
                max = count[i];
                j = i;
            }
        }

        if (found) {
            return j;
        }
        return -1;

    }
}
