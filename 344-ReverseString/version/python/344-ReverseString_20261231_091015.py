# Last updated: 12/31/2026, 9:10:15 AM
1class Solution:
2    def reverseString(self, s: list[str]) -> None:
3        """
4        Do not return anything, modify s in-place instead.
5        """
6        left =0
7        right =len(s)-1
8        while left<right:
9            s[left], s[right] = s[right], s[left]
10
11            left+=1
12            right-=1
13