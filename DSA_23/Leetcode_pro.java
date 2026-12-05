public class Leetcode_pro {
    // 215. Kth Largest Element in an Array
    public static int partition(int nums[], int low, int high) {
        int pivot = nums[high];
        int i = low-1;

        for (int j = low; j < high; j++) {
            if (nums[j] < pivot) {
                i++;
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        // swap with pivot
        // i++;
        int temp = nums[i+1];
        nums[i+1] = nums[high];
        nums[high] = temp;
        return i+1;

    }

    public static int  QuickSort(int [] nums, int low ,int high, int target){
        if (low > high) {
            return -1;
        }
        int pidx = partition(nums,low ,high);

        if(pidx==target){
            return nums[pidx];
        }
        if(pidx<target){
            return QuickSort(nums, pidx+1, high, target);
        }
        return QuickSort(nums, low, pidx-1, target);
    }

    public static int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        return QuickSort(nums, 0, nums.length - 1, target);

    }

    public static void main(String[] args) {
        int nums [] ={3,2,1,5,6,4};
        int k = 1;
       int ans = findKthLargest(nums, k);
       System.out.println(ans);


    }
}
