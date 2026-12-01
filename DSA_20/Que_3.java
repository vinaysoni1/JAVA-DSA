import java.util.ArrayList;
import java.util.List;

class Que_3 {
    public static void helper(int[] nums, List<Integer> current, List<List<Integer>> res, boolean[] used) {

        // basecase
        if (current.size() == nums.length) {
            res.add(new ArrayList<>(current));

            return;

        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i] == false) {
                // choose
                current.add(nums[i]);
                used[i] = true;

                // explore
                helper(nums, current, res, used);

                // backtrack

                current.remove(current.size() - 1);
                used[i] = false;
            }

        }

    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        helper(nums, current, res, used);

        return res;

    }

    public static void main(String[] args) {
        Que_3 obj = new Que_3();
        int[] nums = { 1, 2, 3 };

        List<List<Integer>> result = obj.permute(nums);

        System.out.println(result);
    }
}
