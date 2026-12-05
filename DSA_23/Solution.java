import java.util.*;

public class Solution {
    // 215. Kth Largest Element in an Array
    static Random random = new Random();
    public static int partition(int nums[], int low, int high) {
         int randomIndex = low + random.nextInt(high - low + 1);
         int temp = nums[randomIndex];
         nums[randomIndex] = nums[high];
         nums[high]=temp;
        int pivot = nums[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (nums[j] < pivot) {
                i++;
               temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        // swap with pivot
        // i++;
         temp = nums[i + 1];
        nums[i + 1] = nums[high];
        nums[high] = temp;
        return i + 1;

    }

    public static int QuickSort(int[] nums, int low, int high, int target) {
        while (low <= high) {
            int pidx = partition(nums, low, high);
            if (pidx == target) {
                return nums[pidx];
            }
            if (pidx < target) {
                low = pidx + 1;
            } else {
                high = pidx - 1;
            }

        }
        return -1;
    }

    public static int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        return QuickSort(nums, 0, nums.length - 1, target);

    }

    public static void main(String[] args) {
        int nums[] = { 3, 2, 1, 5, 6, 4 };
        int k = 1;
        int ans = findKthLargest(nums, k);
        System.out.println(ans);

    }
}

