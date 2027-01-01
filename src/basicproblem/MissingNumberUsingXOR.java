package basicproblem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MissingNumberUsingXOR {

    MissingNumberUsingXOR missingNumberUsingXOR = new MissingNumberUsingXOR();

    static void main() {


        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};


//        int ans = findMissing(nums);
//
//        System.out.println(ans);


        List<Integer> integerList = findDis_appeared_Numbers(nums);
        System.out.println(integerList);

    }

    private static List<Integer> findDis_appeared_Numbers(int[] nums) {


        List<Integer> ans = new ArrayList<>();
        Set<Integer> set = new HashSet<Integer>();
        for (int n : nums) {
            set.add(n);
        }

        for (int i = 1; i < nums.length; i++) {

            if (!set.contains(i)) {
                ans.add(i);
            }
        }
        return ans;

    }

    private static int findMissing(int[] nums) {
        int xor = 0;

        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ i ^ nums[i];
        }

        return xor ^ nums.length;
    }
}
