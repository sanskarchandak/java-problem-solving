1class Solution {
2    public void reverseString(char[] s) 
3    {
4        int r = s.length -1;
5        char temp;
6        for(int i = 0; i < r; i++)
7        {
8            temp = s[i];
9            s[i] = s[r];
10            s[r] = temp;
11            r--;
12        }
13    }
14}