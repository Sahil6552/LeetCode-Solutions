class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int idx = 0;
        sub(nums,0,ans,list);
        return ans;
    }
     public static void sub(int[] nums, int idx,  List<List<Integer>> ans, List<Integer> list){
        if(idx==nums.length){
            if(!ans.contains(list)){
                ans.add(new ArrayList<>(list));
                 
            }
            return;  
           
        }
        list.add(nums[idx]);
        sub(nums,idx+1,ans,list);
        list.remove(list.size()-1);
        sub(nums,idx+1,ans,list);
    }
}