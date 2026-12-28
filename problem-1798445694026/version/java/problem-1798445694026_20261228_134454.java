// Last updated: 12/28/2026, 1:44:54 PM
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        k = k % n;
5        reverse(nums, 0, n - 1);
6        reverse(nums, 0, k - 1);
7        reverse(nums, k, n - 1);
8    }
9
10    public void reverse(int[] nums, int start, int end) {
11        while (start < end) {
12
13            int temp = nums[start];
14            nums[start] = nums[end];
15            nums[end] = temp;
16
17            start++;
18            end--;
19        }
20    }
21}