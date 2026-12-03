class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int idx = 1;
        solve(n,k,ans,list,idx);
        return ans;
    }
    public void solve(int n, int k, List<List<Integer>> ans, List<Integer> list,int idx){
        if(list.size()==k){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(list.size()>k) return;
        for(int i = idx;i<=n;i++){
            list.add(i);
            solve(n,k,ans,list,i+1);
            list.remove(list.size()-1);
        }
    }
}