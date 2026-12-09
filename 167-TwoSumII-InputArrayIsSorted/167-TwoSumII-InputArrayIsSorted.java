// Last updated: 09/12/2026, 11:26:46
1class Solution {
2    public int[] twoSum(int[] numbers, int target) {
3        int left = 0;
4        int right = numbers.length - 1;
5
6        while (left < right) {
7            int sum = numbers[left] + numbers[right];
8
9            if (sum == target) {
10                return new int[]{left + 1, right + 1};
11            }
12            else if (sum > target) {
13                right--;
14            }
15            else {
16                left++;
17            }
18        }
19
20        return new int[0];
21    }
22}