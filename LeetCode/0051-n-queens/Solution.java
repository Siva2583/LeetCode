class Solution {
    static boolean[] row;
    static boolean[] col;
    static boolean[] maxi;
    static boolean[] mini;
    static char[][] mat;

    public void solve(int i,char[][] mat,List<List<String>> sol){
        int n=mat[0].length;
        if(i == n) {
        List<String> s = new ArrayList<>();

        for(int r = 0; r < n; r++) {
            s.add(new String(mat[r]));
        }

        sol.add(s);
        return;
        }
        for(int j=0;j<n;j++){
            if(!row[i] && !col[j] && !maxi[i+j] && !mini[i-j+n-1]){
                row[i]=true;
                col[j]=true;
                maxi[i+j]=true;
                mini[i-j+n-1]=true;
                mat[i][j]='Q';
                solve(i+1,mat,sol);
                mat[i][j]='.';
                row[i]=false;
                col[j]=false;
                maxi[i+j]=false;
                mini[i-j+n-1]=false;

            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        row=new boolean[n];
        col=new boolean[n];
        maxi=new boolean[2*n];
        mini=new boolean[2*n];
        List<List<String>> sol=new ArrayList<>();
        mat=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(mat[i],'.');
        }
        solve(0,mat,sol);
        // for(int i=0;i<n;i++){
        //     List<String> s=new ArrayList<>();
        //     for(int j=0;j<n;j++){
        //         s.add(mat[i][j]+"");
        //     }
        //     sol.add(s);
        // }
        return sol;

        
    }
}