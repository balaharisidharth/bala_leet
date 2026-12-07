// Last updated: 07/12/2026, 11:18:26
1class Solution {
2    public int findMin(int[] nums) {
3        int left=0;
4        int right=nums.length-1;
5        while(left<right){
6            int mid=left+(right-left)/2;
7            if(nums[mid]> nums[right]){
8                left=mid+1;
9            }
10            else{
11                right=mid;
12            }
13        }
14        return nums[left];
15    }
16}