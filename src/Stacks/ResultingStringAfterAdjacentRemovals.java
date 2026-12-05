package Stacks;

import java.util.Stack;

class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); ++i) {
            char cur = s.charAt(i);

            if (st.length() > 0) {
                int diff = Math.abs(cur - st.charAt(st.length() - 1));

                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(cur);
        }

        return st.toString();
    }
}
