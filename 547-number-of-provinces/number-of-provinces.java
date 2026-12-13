class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[] visit=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!visit[i]){
                count++;
                dfs(isConnected,visit,i);
            }
        }
        return count;
    }
    public void dfs(int[][]arr, boolean[]visit, int city){
        visit[city]=true;
        for(int i=0;i<arr.length;i++){
            if(arr[city][i]==1 && !visit[i]) dfs(arr,visit,i); 
        }
    }
}