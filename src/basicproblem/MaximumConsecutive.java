package basicproblem;

import java.util.Arrays;

public class MaximumConsecutive {
    static void main() {


        //  int[] nums = new int[]{1, 0, 1, 1, 0, 1};

//        int ans = findMaximum_Consecutive(nums);
//
//
//        System.out.println(ans);


        int[] nums = new int[]{2, 2, 1, 1, 1, 2, 2};

        int len = nums.length / 2;

        System.out.println(len);


        int ans = findMajorityElement(nums);

        System.out.println(ans);
    }

    private static int findMajorityElement(int[] nums) {


        int max = 0;


        int[] count = new int[nums.length + 1];


        for (int n : nums) {
            count[n]++;
        }

        System.out.println(Arrays.toString(count));
        return 0;


    }

    private static int findMaximum_Consecutive(int[] nums) {


        int max = 0;
        int count = 0;
        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i] == 1) {
                count++;
            } else {
                count = 0;
            }
            if (count > max) {
                max = count;
            }
        }

        return max;


    }
}
