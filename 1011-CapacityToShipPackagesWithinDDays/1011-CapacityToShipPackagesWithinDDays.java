// Last updated: 09/12/2026, 08:50:52
1
2class Solution {
3    public int shipWithinDays(int[] weights, int days) {
4
5        int left = 0;
6        int right = 0;
7
8        for (int i = 0; i < weights.length; i++) {
9            left = Math.max(left, weights[i]);
10            right += weights[i];
11        }
12
13        while (left < right) {
14
15            int mid = left + (right - left) / 2;
16
17            int count = 1;
18            int load = 0;
19
20            for (int i = 0; i < weights.length; i++) {
21
22                if (load + weights[i] > mid) {
23                    count++;
24                    load = weights[i];
25                } else {
26                    load += weights[i];
27                }
28            }
29
30            if (count > days) {
31                left = mid + 1;
32            } else {
33                right = mid;
34            }
35        }
36
37        return left;
38    }
39}
40