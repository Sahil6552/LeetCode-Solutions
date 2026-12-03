class Solution {
    public List<List<Integer>> combinationSum2(int[] arr, int tar) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(arr);
        boolean[] visited = new boolean[arr.length];
        int idx = 0;
        solve(arr,tar,ans,list,visited,idx);
        return ans;
    }
    public void solve(int[] arr, int tar, List<List<Integer>> ans, List<Integer> list,  boolean[] visited,int idx){
        if(tar==0){
            if(!ans.contains(list)){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        if(tar<0) return;
        for(int i = idx;i<arr.length;i++){
            // if(visited[i])  continue;
            if(i>0 && arr[i]==arr[i-1] && !visited[i-1]){
                continue;
            }
            list.add(arr[i]);
            visited[i] = true;
            solve(arr,tar-arr[i],ans,list,visited,i+1);
            list.remove(list.size()-1);
            visited[i] = false;
        }
    }
}