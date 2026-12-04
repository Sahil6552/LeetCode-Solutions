class Solution {
     List<List<String>> ans = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] arr = new char[n][n];
        for(int i = 0;i<n;i++){
            for(int j = 0;j<n;j++){
                arr[i][j] = '.';
            }
        }
        solve(0,n,arr);
        return ans;
    }
    public void solve(int row,int n,char[][] arr){
        if(row==n){
            List<String> list = new ArrayList<>();
            for(int i = 0;i<n;i++){
                list.add(new String(arr[i]));
            }
            ans.add(list);
            return;
        }
        for(int j = 0;j<n;j++){
            if(isValid(arr,row,j,n)){
                arr[row][j] = 'Q';
                solve(row+1,n,arr);
                arr[row][j] = '.';
            }
        }
    }
    public boolean isValid(char[][] arr, int row,  int col, int n){
        int c = row-1;
        int d = col-1;
        while(c>=0 && d>=0){
            if(arr[c][d]=='Q') return false;
            c--;
            d--;
        }
        for(int i = 0;i<row;i++){
            if(arr[i][col]=='Q') return false;
        }
        int a = row-1;
        int b = col+1;
        while(a>=0 && b<n){
            if(arr[a][b]=='Q') return false;
            a--;
            b++;
        }
        return true;
    }
}