// Last updated: 12/28/2026, 2:33:58 PM
1class Solution {
2    public boolean checkEqualPartitions(int[] nums, long target) {
3
4        int n = nums.length;
5        long total = 1;
6        for (int num : nums) {
7            total *= num;
8        }
9
10        if (total != target * target) {
11            return false;
12        }
13        for (int mask = 1; mask < (1 << n) - 1; mask++) {
14
15            long product = 1;
16
17            for (int i = 0; i < n; i++) {
18
19                if ((mask & (1 << i)) != 0) {
20                    product *= nums[i];
21                }
22            }
23
24            if (product == target) {
25                return true;
26            }
27        }
28        return false;
29    }
30}