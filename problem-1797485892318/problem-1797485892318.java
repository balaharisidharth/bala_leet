// Last updated: 17/12/2026, 11:08:12
1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class Solution {
17    public List<Integer> postorderTraversal(TreeNode root) {
18        List<Integer> res = new ArrayList<>();
19        postorder(root, res);
20        return res;        
21    }
22
23    private void postorder(TreeNode node, List<Integer> res) {
24        if (node == null) return;
25        postorder(node.left, res);
26        postorder(node.right, res);
27        res.add(node.val);
28    }
29}