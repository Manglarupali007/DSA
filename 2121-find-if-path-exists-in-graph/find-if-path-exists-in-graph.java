class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int []edge:edges){
            int u=edge[0];
            int v=edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean []visit=new boolean[n];
        return dfs(source,destination,adj,visit);
    }
    static boolean dfs(int node,int dest,ArrayList<ArrayList<Integer>> adj,boolean visit[]){
        if(node==dest) return true;
        visit[node]=true;
        for(int x:adj.get(node)){
            if(!visit[x]){
                if(dfs(x,dest,adj,visit)) return true;
            }
        }
        return false;
    }
}