1class Solution {
2    public boolean isValid(String s) 
3    {
4        Deque<Character> stack = new ArrayDeque<>();
5        for(int i =0 ; i < s.length(); i++)
6        {
7            char ch = s.charAt(i);
8            if(ch == '(' || ch == '[' || ch == '{') 
9            {
10              stack.push(ch);
11            }else if( stack.isEmpty())
12            {
13                return false;
14            }else{        
15            char top = stack.peek();
16            if((top == '(' && ch == ')') ||(top == '[' && ch == ']') || (top == '{' && ch == '}') )
17            {
18               stack.pop();
19            }else{
20                return false;
21            }
22            }
23        }
24       return stack.isEmpty();
25    }
26}