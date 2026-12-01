class Solution {
    public List<String> generateParenthesis(int n) {
       List<String> ans = new ArrayList<>();
       StringBuilder sb = new StringBuilder();
       int open = 0;
       int close = 0;
        solve(n,ans,sb,open,close);
        return ans;
    }
    public void solve(int n,List<String> ans, StringBuilder sb,int open,  int close){
        if(sb.length()==2*n ){
            ans.add(sb.toString());
            return;
        }
        if(open<n){
            sb.append('(');
            solve(n,ans,sb,open+1,close);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(')');
            solve(n,ans,sb,open,close+1);
            sb.deleteCharAt(sb.length()-1);
        }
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