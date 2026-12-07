// Last updated: 07/12/2026, 09:17:16
1class Solution {
2    public int search(int[] nums, int target) {
3        int left=0;
4        int right=(nums.length) -1;
5        while(left<=right){
6            int mid=left+(right-left)/2;
7            if(nums[mid]==target){
8                return mid;
9            }
10            else if(nums[mid]>target){
11                right=mid-1;
12            }
13            else{
14                left=mid+1;
15            }
16        }
17        return -1;
18    }
19}