import java.util.ArrayList;
import java.util.List;
// subset Leetcode
public class Subset {
    public static void findSubset(int[] nums, int idx, List<Integer> ans, List<List<Integer>> Allsubset) {

        // base case
        if(idx== nums.length){
            Allsubset.add(new ArrayList<>(ans));
            return ;
        }

        // choice 1 include
        ans.add(nums[idx]);
        findSubset(nums, idx + 1, ans, Allsubset);

        // backtrack
        ans.remove(ans.size() - 1);

        // exit
        findSubset(nums, idx + 1, ans, Allsubset);

    }

    public static List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> Allsubset = new ArrayList<>();
        findSubset(nums, 0, new ArrayList<>(), Allsubset);
        return Allsubset;

    }

    public static void main(String[] args) {

        int nums[] = { 1, 2, 3 };
         List<List<Integer>> result = subsets(nums);
        System.out.println(result);

    }
}
