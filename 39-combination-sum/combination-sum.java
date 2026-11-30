class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        solve(0,candidates,target,temp,ans);
        return ans;
    }
    void solve(int idx, int candidates[], int target,List<Integer> temp, List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(idx==candidates.length) return;
        if(candidates[idx]<=target){
            temp.add(candidates[idx]);
            solve(idx,candidates,target-candidates[idx],temp,ans);
            temp.remove(temp.size()-1);
        }
         solve(idx+1,candidates,target,temp,ans);
    }
}