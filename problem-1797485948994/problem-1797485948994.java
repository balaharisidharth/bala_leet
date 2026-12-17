// Last updated: 17/12/2026, 11:09:08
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
17    public boolean isSymmetric(TreeNode root) {
18    if(root==null)  return true;
19    
20    Stack<TreeNode> stack = new Stack<TreeNode>();
21    TreeNode left, right;
22    if(root.left!=null){
23        if(root.right==null) return false;
24        stack.push(root.left);
25        stack.push(root.right);
26    }
27    else if(root.right!=null){
28        return false;
29    }
30        
31    while(!stack.empty()){
32        if(stack.size()%2!=0)   return false;
33        right = stack.pop();
34        left = stack.pop();
35        if(right.val!=left.val) return false;
36        
37        if(left.left!=null){
38            if(right.right==null)   return false;
39            stack.push(left.left);
40            stack.push(right.right);
41        }
42        else if(right.right!=null){
43            return false;
44        }
45            
46        if(left.right!=null){
47            if(right.left==null)   return false;
48            stack.push(left.right);
49            stack.push(right.left);
50        }
51        else if(right.left!=null){
52            return false;
53        }
54    }
55    
56    return true;
57}
58}