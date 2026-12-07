class Solution {
    public boolean isPalindrome(int x) 
    {
        String str = String.valueOf(x);
        Boolean result = true;
        int last = str.length() - 1;
        for(int i = 0; i < str.length(); i++)
        {
            if(i != last && last > i)
            {
                if(str.charAt(i) == str.charAt(last))
                {
                    result = true;
                }else
                {
                    return false;
                }
            }else if(i == last)
            {
                result = true;
                continue;
            }   
            last--;       
        }
     return result ;   

    }
}