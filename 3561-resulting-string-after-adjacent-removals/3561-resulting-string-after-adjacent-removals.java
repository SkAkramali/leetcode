class Solution {
    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(char cur : s.toCharArray()) {
            if(stack.size() > 0 && (isValid(stack.peek(), cur))) {
                stack.pop();
                continue;
            }

            stack.push(cur);
        }

        if(stack.size() == 0) return "";
        StringBuilder sb  = new StringBuilder();
        while(stack.size() != 0) {
            sb.append(stack.removeLast());
        }
        return sb.toString();
    }

    public boolean isValid(char a, char b) {
        return Math.abs(a - b) == 1 ||
                Math.abs(a - b) == 25;
    }
}