// Last updated: 09/12/2026, 11:27:25
1class Solution {
2  public void sortColors(int[] nums) {
3    int l = 0;
4    int r = nums.length - 1;
5
6    for (int i = 0; i <= r;)
7      if (nums[i] == 0)
8        swap(nums, i++, l++);
9      else if (nums[i] == 1)
10        ++i;
11      else
12        swap(nums, i, r--);
13  }
14
15  private void swap(int[] nums, int i, int j) {
16    final int temp = nums[i];
17    nums[i] = nums[j];
18    nums[j] = temp;
19  }
20}