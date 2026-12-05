class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();

        for(char ch : s.toCharArray()){
            if(!stack.isEmpty()){
                char top = stack.peek();
                if(Math.abs(top - ch) == 1 ||
                Math.abs(top - ch) == 25){
                    stack.pop();
                    continue;
                }
            }
            stack.push(ch);
        }
        StringBuilder ans = new StringBuilder();
        while(!stack.isEmpty()){
            ans.append(stack.pop());
        }
        return ans.reverse().toString();
    }
}