class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int res[] = new int[m + n];
        int left = 0;
        int right = 0;
        int idx = 0;

        while (left < m && right < n) {
            if (nums1[left] <= nums2[right]) {
                res[idx] = nums1[left];
                left++;
                idx++;
            }
            else {
                res[idx] = nums2[right];
                right++;
                idx++;
            }
        }

        while (left < m) {
            res[idx] = nums1[left];
            left++;
            idx++;
        }
        while (right < n) {
            res[idx] = nums2[right];
            right++;
            idx++;
        }

        for (int i = 0; i < res.length; i++) {
            nums1[i] = res[i];
        }
    }
}