class Solution {
    public String replaceDigits(String s) {
        if(s.length() == 1) return s;
        StringBuilder sb = new StringBuilder();
        for(int index = 0; index < s.length(); index++) {
            if((index) % 2 == 0) {
                sb.append(s.charAt(index));
            } else {
                int shift = s.charAt(index) - '0';
                char ch = (char) (s.charAt(index - 1) + shift);
                sb.append(ch);

            }
        }

        return sb.toString();
    }
}