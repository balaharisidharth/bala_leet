// Last updated: 17/12/2026, 09:11:47
1class Solution {
2    public void reverseString(char[] s) {
3        char [] r=new char[s.length];
4        int rev=s.length-1;
5        for(int i=0;i<r.length;i++){
6            r[i]=s[rev];
7            rev--;
8        }
9        for(int i=0;i<r.length;i++){
10            s[i]=r[i];
11        }
12
13    }
14}