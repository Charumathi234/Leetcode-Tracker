// Last updated: 12/31/2026, 2:14:31 PM
1
2import java.util.*;
3
4class Solution {
5    public List<Integer> findAnagrams(String s, String p) {
6
7        List<Integer> result = new ArrayList<>();
8
9        if (s.length() < p.length()) {
10            return result;
11        }
12
13        int[] count = new int[26];
14
15        for (char c : p.toCharArray()) {
16            count[c - 'a']++;
17        }
18
19        int left = 0;
20
21        for (int right = 0; right < s.length(); right++) {
22
23            count[s.charAt(right) - 'a']--;
24
25            if (right - left + 1 > p.length()) {
26                count[s.charAt(left) - 'a']++;
27                left++;
28            }
29
30            if (right - left + 1 == p.length()) {
31
32                boolean valid = true;
33
34                for (int i = 0; i < 26; i++) {
35                    if (count[i] != 0) {
36                        valid = false;
37                        break;
38                    }
39                }
40
41                if (valid) {
42                    result.add(left);
43                }
44            }
45        }
46
47        return result;
48    }
49}
50