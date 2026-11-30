package Stacks;

import java.util.Stack;

public class MinimumRemoveToMakeValidParentheses {
    public static void main(String[] args) {
        System.out.println(new Solution().minRemoveToMakeValid("lee(t(c)o)de)"));
    }
}

class Solution {

    class Pair{
        char first;
        int second;

        Pair(char first,int second){
            this.first=first;
            this.second=second;
        }
    }

    public String minRemoveToMakeValid(String s) {
        Stack<Pair> st=new Stack<>();
        for(int i=0;i<s.length();++i){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(new Pair(ch,i));
            } else if(ch==')'){
                if(st.empty() || st.peek().first!='('){
                    st.push(new Pair(ch,i));
                } else {
                    st.pop();
                }
            }
        }
        StringBuilder temp=new StringBuilder(s);
        while(!st.empty()){
            temp.setCharAt(st.peek().second,'#');
            st.pop();
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<temp.length();++i){
            if(temp.charAt(i)!='#'){
                res.append(temp.charAt(i));
            }
        }
        return res.toString();
    }
}
