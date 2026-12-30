class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> _stack = new Stack<>();
        int inValidClosing = 0;
        for(char c : s.toCharArray()){
            if(c == '('){
                _stack.push(c);
            }
            else if(c == ')'){
                if(!_stack.isEmpty()) _stack.pop();
                else{
                    inValidClosing++;
                }
            }
        }

        int inValidOpenings = 0;
        while(!_stack.isEmpty()){
            inValidOpenings++;
            _stack.pop();
        }

        return inValidOpenings + inValidClosing;
    }
}