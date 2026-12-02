package Graph;

import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;++i){
            adj.add(new ArrayList<>());
        }
        for(List<Integer> edge:pairs){
            int u=edge.get(0);
            int v=edge.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited=new boolean[n];

        StringBuilder res=new StringBuilder(s);

        for(int i=0;i<n;++i){
            if(!visited[i]){
                StringBuilder temp=new StringBuilder();
                List<Integer> idx=new ArrayList<>();
                dfs(i,s,visited,temp,idx,adj);
                char[] arr = temp.toString().toCharArray();
                Arrays.sort(arr);
                temp = new StringBuilder(new String(arr));
                Collections.sort(idx);
                for(int j=0;j<idx.size();++j){
                    res.setCharAt(idx.get(j),temp.charAt(j));
                }
            }
        }
        return res.toString();
    }

    void dfs(int node,String s,boolean[] visited,StringBuilder temp,List<Integer> idx,List<List<Integer>> adj){
        temp.append(s.charAt(node));
        idx.add(node);
        visited[node]=true;
        for(Integer child:adj.get(node)){
            if(!visited[child]){
                dfs(child,s,visited,temp,idx,adj);
            }
        }
    }
}


class Solution {

    int find(int node,int[] par){
        if(node==par[node]){
            return node;
        } else {
            return par[node]=find(par[node],par);
        }
    }

    void union(int nodeA,int nodeB,int[] par){
        nodeA=find(nodeA,par);
        nodeB=find(nodeB,par);
        if(nodeA==nodeB){
            return;
        }
        par[nodeB]=nodeA;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int[] par=new int[n];
        for(int i=0;i<n;++i){
            par[i]=i;
        }
        for(List<Integer> pair:pairs){
            Integer u=pair.get(0);
            Integer v=pair.get(1);
            union(u,v,par);
        }
        Map<Integer,List<Integer>> mp=new HashMap<>();
        for(int i=0;i<par.length;++i){
            int root=find(i,par);
            mp.computeIfAbsent(root,k -> new ArrayList<>()).add(i);
        }
        StringBuilder res=new StringBuilder(s);
        for(Map.Entry<Integer,List<Integer>> entry:mp.entrySet()){
            Collections.sort(entry.getValue());
            StringBuilder temp = new StringBuilder();
            for (Integer i : entry.getValue()) {
                temp.append(s.charAt(i));
            }
            char[] charArr = temp.toString().toCharArray();
            Arrays.sort(charArr);
            temp=new StringBuilder(new String(charArr));
            for(int i=0;i<entry.getValue().size();++i){
                res.setCharAt(entry.getValue().get(i),temp.charAt(i));
            }
        }
        return res.toString();
    }
}
