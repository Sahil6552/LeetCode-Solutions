class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        boolean[] visited = new boolean[nums.length];
        solve(nums,ans,list,visited);
        return ans;
    }
    public void solve(int[] nums, List<List<Integer>> ans, List<Integer> list,boolean[] visited){
        if(list.size()==nums.length){
            if(!ans.contains(list)){
                ans.add(new ArrayList<>(list));
            }
        }
        
        for(int i = 0;i<nums.length;i++){
            if(visited[i]) continue;
            if(i>0 && nums[i]==nums[i-1] && !visited[i-1]){
                continue;
            }
            list.add(nums[i]);
            visited[i] = true;
            solve(nums,ans,list,visited);
            list.remove(list.size()-1);
            visited[i] = false;
        }
    }
}