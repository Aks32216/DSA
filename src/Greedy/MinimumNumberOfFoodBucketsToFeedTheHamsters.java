package Greedy;

class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder temp=new StringBuilder(hamsters);
        int donutCount=0;
        int n=temp.length();
        for(int i=0;i<n;++i){
            char ch=temp.charAt(i);
            if(ch=='H'){
                if((i-1>=0 && temp.charAt(i-1)=='D') || (i+1<n && temp.charAt(i+1)=='D')){
                    continue;
                }
                if(i+1<n && temp.charAt(i+1)=='.'){
                    donutCount++;
                    temp.setCharAt(i+1,'D');
                    continue;
                }
                if(i-1>=0 && temp.charAt(i-1)=='.'){
                    donutCount++;
                    temp.setCharAt(i-1,'D');
                    continue;
                }
                return -1;
            }
        }
        return donutCount;
    }
}
