// Last updated: 12/29/2026, 8:25:40 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3
4        int count = 0;
5        int max = 0;
6
7        for (int num : nums) {
8
9            if (num == 1) {
10                count++;
11            } else {
12                count = 0;
13            }
14
15            max = Math.max(max, count);
16        }
17
18        return max;
19    }
20}