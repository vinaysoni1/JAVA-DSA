
// import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
// subset 2 duplicate set remove

public class Subset2 {
    public static void finsubset(int[] nums, int idx, List<Integer> ans, List<List<Integer>> Allsubset) {
        Allsubset.add(new ArrayList<>(ans));

        for (int i = idx; i < nums.length; i++) {
            if (i > idx && nums[i] == nums[i - 1]) {
                continue;
            }

            // include
            ans.add(nums[i]);

            // backtack

            finsubset(nums, i + 1, ans, Allsubset);

            ans.remove(ans.size() - 1);

        }
    }

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> Allsubset = new ArrayList<>();

        Arrays.sort(nums);
        finsubset(nums, 0, new ArrayList<>(), Allsubset);
        return Allsubset;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 2 };
        List<List<Integer>> res = subsetsWithDup(nums);
        System.out.println(res);

    }
}
