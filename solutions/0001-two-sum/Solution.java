class Solution {
    public int[] twoSum(int[] nums, int target) {
    int temp;
    int[] temp2 = new int[2];
    int r = 0,j;
    for(int i =0; i < nums.length; i++)
    {
        for(j=i+1; j < nums.length; j++)
         {
            temp = nums[i] + nums[j];
            if(temp == target)
            {
                temp2[0] = i;
                temp2[1] = j;
                return temp2;
            } 
        }  
    }
return temp2;
   }
    }
