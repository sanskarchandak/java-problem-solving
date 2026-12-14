class Solution {
    public void reverseString(char[] s) 
    {
        int r = s.length -1;
        char temp;
        for(int i = 0; i < r; i++)
        {
            temp = s[i];
            s[i] = s[r];
            s[r] = temp;
            r--;
        }
    }
}
