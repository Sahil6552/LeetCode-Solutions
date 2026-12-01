class Solution {
    public List<String> generateParenthesis(int n) {
       List<String> ans = new ArrayList<>();
       StringBuilder sb = new StringBuilder();
        solve(n,ans,sb);
        return ans;
    }
    public void solve(int n,List<String> ans, StringBuilder sb){
        if(sb.length()==2*n ){
            if(isValid(sb.toString())){
                 ans.add(sb.toString());
            }
            return;
        }
        sb.append('(');
        solve(n,ans,sb);
        sb.deleteCharAt(sb.length()-1);
        sb.append(')');
        solve(n,ans,sb);
        sb.deleteCharAt(sb.length()-1);
    }
    public boolean isValid(String s){
        int n = 0;
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)=='(') n++;
            else{
                n--;
                if(n<0) return false;
            }
        }
        return  n==0;
    }
}