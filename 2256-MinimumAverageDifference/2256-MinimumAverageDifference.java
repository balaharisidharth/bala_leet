// Last updated: 08/12/2026, 09:45:26
1class Solution {
2    public int minimumAverageDifference(int[] nums) {
3        long dif = Long.MAX_VALUE;
4        long ans = 0;
5        int ans2 = 0;
6        long sum1 = 0;
7        long fra = 0;
8        long fra1 = 0;
9        long ts = 0;
10        long count = nums.length;
11        for (int k = 0; k < nums.length; k++) {
12            ts += nums[k];
13        }
14        for (int i = 0; i < nums.length; i++) {
15            long sum2 = 0;
16            sum1 += nums[i];
17            fra = sum1 / (i + 1);
18            sum2 = ts - sum1;
19            count--;
20            if (count != 0) {
21
22                fra1 = sum2 / count;
23                ans = Math.abs(fra - fra1);
24                if (ans < dif) {
25                    dif = ans;
26                    ans2 = i;
27                }
28            } else {
29                ans = fra;
30                if (ans < dif) {
31                    dif = ans;
32                    ans2 = i;
33                }
34            }
35        }
36        return ans2;
37    }
38}