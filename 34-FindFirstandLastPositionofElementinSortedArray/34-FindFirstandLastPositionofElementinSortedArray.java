// Last updated: 07/12/2026, 12:29:49
1class Solution {
2    public int[] searchRange(int[] nums, int target) {
3        int[] ans = { -1, -1 };
4        int first = -1;
5        int last = -1;
6        int left = 0;
7        int right = nums.length - 1;
8        while (left <= right) {
9            int mid = left + (right - left) / 2;
10            if (nums[mid] == target) {
11                first = mid;
12                right = mid - 1;
13            } else if (nums[mid] < target) {
14                left = mid + 1;
15            } else {
16                right = mid - 1;
17            }
18        }
19        left = 0;
20        right = nums.length - 1;
21        while (left <= right) {
22            int mid = left + (right - left) / 2;
23            if (nums[mid] == target) {
24                last = mid;
25                left = mid + 1;
26            } else if (nums[mid] < target) {
27                left = mid + 1;
28            } else {
29                right = mid - 1;
30            }
31        }
32        ans[0] = first;
33        ans[1] = last;
34        return ans;
35    }
36}