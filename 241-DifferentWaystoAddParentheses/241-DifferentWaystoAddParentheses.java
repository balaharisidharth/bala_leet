// Last updated: 17/12/2026, 09:06:18
1public class Solution {
2    public List<Integer> diffWaysToCompute(String input) {
3        List<Integer> ret = new LinkedList<Integer>();
4        for (int i = 0; i < input.length(); i++) {
5            if (input.charAt(i) == '-' ||
6                    input.charAt(i) == '*' ||
7                    input.charAt(i) == '+') {
8                String part1 = input.substring(0, i);
9                String part2 = input.substring(i + 1);
10                List<Integer> part1Ret = diffWaysToCompute(part1);
11                List<Integer> part2Ret = diffWaysToCompute(part2);
12                for (Integer p1 : part1Ret) {
13                    for (Integer p2 : part2Ret) {
14                        int c = 0;
15                        switch (input.charAt(i)) {
16                            case '+':
17                                c = p1 + p2;
18                                break;
19                            case '-':
20                                c = p1 - p2;
21                                break;
22                            case '*':
23                                c = p1 * p2;
24                                break;
25                        }
26                        ret.add(c);
27                    }
28                }
29            }
30        }
31        if (ret.size() == 0) {
32            ret.add(Integer.valueOf(input));
33        }
34        return ret;
35    }
36}