class Solution {
    public boolean dfs(char[][] dappa, String tholla,int[][] dis,int i,int j,int k){
        if(k == tholla.length()){
            return true;
        }
        if(i < 0 || j < 0 || i >= dappa.length || j >= dappa[0].length){
            return false;
        } 
        if(dappa[i][j] != tholla.charAt(k)){
            return false;
        }
        char pathachu = dappa[i][j];
        dappa[i][j] = '*';
            for(int a = 0; a < dis.length ;a++){
                if(dfs(dappa , tholla , dis, i+dis[a][0] , j+dis[a][1],k+1)){
                    dappa[i][j] = pathachu;                   
                    return true;
                }
            }
        dappa[i][j] = pathachu;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int[][] dis = {{0,1},{1,0},{-1,0},{0,-1}};
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(dfs(board,word,dis,i,j,0)){
                    return true;
                }
            }
        }
        return false;
    }
}