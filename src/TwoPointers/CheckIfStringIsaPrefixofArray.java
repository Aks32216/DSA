package TwoPointers;

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(sb.length()<s.length() || i<words.length) {
            sb.append(words[i]);
            i++;
        }
        System.out.println(sb);
        return sb.toString().equals(s);
    }
}
