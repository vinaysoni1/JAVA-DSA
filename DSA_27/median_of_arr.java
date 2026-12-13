
import java.util.*;

public class median_of_arr {
    // Median of Two Sorted Arrays
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int arr[] = new int[n + m];

        for (int i = 0; i < n; i++) {
            arr[i] = nums1[i];
        }
        for (int j = 0; j < m; j++) {
            arr[n+j] = nums2[j];
        }
        Arrays.sort(arr);

        int len = arr.length;
        if (len % 2 == 1) {
            return arr[len / 2];
        }
        return ((long) arr[len / 2 - 1] + arr[len / 2]) / 2.0;
    }

    public static void main(String[] args) {
        int[] nums1 = { 1, 2 };
        int[] nums2 = { 3, 4 };
        System.out.println(findMedianSortedArrays(nums1, nums2));

    }
}
