// Last updated: 12/29/2026, 8:27:48 PM
1import java.util.*;
2
3class Solution {
4    public List<Integer> spiralOrder(int[][] matrix) {
5        List<Integer> result = new ArrayList<>();
6        int top = 0;
7        int bottom = matrix.length - 1;
8        int left = 0;
9        int right = matrix[0].length - 1;
10        while (top <= bottom && left <= right) {
11            for (int i = left; i <= right; i++) {
12                result.add(matrix[top][i]);
13            }
14            top++;
15            for (int i = top; i <= bottom; i++) {
16                result.add(matrix[i][right]);
17            }
18            right--;
19            if (top <= bottom) {
20                for (int i = right; i >= left; i--) {
21                    result.add(matrix[bottom][i]);
22                }
23                bottom--;
24            }
25            if (left <= right) {
26                for (int i = bottom; i >= top; i--) {
27                    result.add(matrix[i][left]);
28                }
29                left++;
30            }
31        }
32        return result;
33    }
34}