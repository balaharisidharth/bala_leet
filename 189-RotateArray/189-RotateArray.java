// Last updated: 07/12/2026, 15:09:29
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length ;
4        k=k%n;
5        int[] arr = new int[n];
6        int j = 0;
7        for (int i = nums.length - k; i < n; i++) {
8            arr[j] = nums[i];
9            j++;
10        }
11        for (int i = 0; i < n - k; i++) {
12            arr[j] = nums[i];
13            j++;
14        }
15        for (int i = 0; i < n; i++) {
16            nums[i] = arr[i];
17        }
18    }
19}