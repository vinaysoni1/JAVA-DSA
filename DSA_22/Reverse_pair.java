public class Reverse_pair {
    public static int mergePair(int[] nums, int si, int mid, int ei) {
        int count = 0;
        int j = mid + 1;
        for (int i = si; i <= mid; i++) {
            while (j <= ei && nums[i] > 2L * nums[j]) {
                j++;

            }
            count += j - (mid + 1);
        }
        return count;
    }

    public static void merge(int nums[], int si, int mid, int ei) {
        int merged[] = new int[ei - si + 1];
        int idx1 = si;
        int idx2 = mid + 1;
        int x = 0;
        while (idx1 <= mid && idx2 <= ei) {

            if (nums[idx1] <= nums[idx2]) {
                merged[x++] = nums[idx1++];
            } else {
                merged[x++] = nums[idx2++];
            }

        }

        while (idx1 <= mid) {
            merged[x++] = nums[idx1++];
        }
        while (idx2 <= ei) {
            merged[x++] = nums[idx2++];
        }

        for (int i = 0, j = si; i < merged.length; i++, j++) {
            nums[j] = merged[i];
        }

    }

    public static int mergeSort(int[] nums, int si, int ei) {
        if (si >= ei) {
            return 0;
        }
        int mid = si + (ei - si) / 2;
        int count = mergeSort(nums, si, mid);

        // count pair right half
        count += mergeSort(nums, mid + 1, ei);

        // count cross pair
        count += mergePair(nums, si, mid, ei);

        merge(nums, si, mid, ei);
        return count;
    }

    public static int reversePairs(int[] nums) {

        return mergeSort(nums, 0, nums.length - 1);
    }

    public static void main(String[] args) {
        int[] nums = {1,3,2,3,1};
       int res = reversePairs(nums);
       System.out.println(res);
    }
}
