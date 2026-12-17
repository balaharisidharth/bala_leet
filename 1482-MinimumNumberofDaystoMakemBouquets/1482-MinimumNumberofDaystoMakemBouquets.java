// Last updated: 17/12/2026, 11:11:40
1class Solution {
2    public int minDays(int[] bloomDay, int m, int k) {
3        if ((long) m * k > bloomDay.length) return -1;
4
5        int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
6        for (int d : bloomDay) {
7            lo = Math.min(lo, d);
8            hi = Math.max(hi, d);
9        }
10
11        while (lo < hi) {
12            int mid = lo + (hi - lo) / 2;
13            if (canMake(bloomDay, mid, m, k)) hi = mid;
14            else lo = mid + 1;
15        }
16        return lo;
17    }
18
19    private boolean canMake(int[] bloomDay, int day, int m, int k) {
20        int bouquets = 0, run = 0;
21        for (int d : bloomDay) {
22            if (d <= day) {
23                if (++run == k) {
24                    bouquets++;
25                    run = 0;
26                    if (bouquets == m) return true;
27                }
28            } else {
29                run = 0;
30            }
31        }
32        return false;
33    }
34}