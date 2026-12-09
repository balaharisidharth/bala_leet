// Last updated: 09/12/2026, 11:26:06
1class Solution {
2    public int minSpeedOnTime(int[] dist, double hour) {
3        int low = 1, high = (int) 1e7;
4        int ans = -1;
5        while (low <= high) {
6            int mid = low + (high - low) / 2;
7            if (canReach(dist, hour, mid)) {
8                ans = mid;
9                high = mid - 1;
10            } else {
11                low = mid + 1;
12            }
13        }
14        return ans;
15    }
16
17    private boolean canReach(int[] dist, double hour, int speed) {
18        double time = 0.0;
19        for (int i = 0; i < dist.length; i++) {
20            double t = (double) dist[i] / speed;
21            if (i != dist.length - 1) {
22                time += Math.ceil(t);
23            } else {
24                time += t;
25            }
26        }
27        return time <= hour;
28    }
29}