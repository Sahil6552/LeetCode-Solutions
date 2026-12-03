class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int tar) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int idx = 0;
        solve(arr,tar,ans,list,idx);
        return ans;
    }
    public void solve(int[] arr, int tar, List<List<Integer>> ans,List<Integer> list,int idx){
        if(tar==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(tar<0) return;
        for(int i = idx;i<arr.length;i++){
            list.add(arr[i]);
            solve(arr,tar-arr[i],ans,list,i);
            list.remove(list.size()-1);
        }
    }
}