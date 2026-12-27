class Solution {

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();

        char board[][] = new char[n][n];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j]='.';
            }
        }

        nQueen(board, 0, ans);
        return ans;
    }

    public static void nQueen(char board[][], int row,
                              List<List<String>> ans){
        // base case
        if(row == board.length){
            ans.add(saveBoard(board));
            return;
        }

        // column loop
        for(int j=0; j<board.length; j++){
            if(isSafe(board, row, j)){
                board[row][j]='Q';
                nQueen(board, row+1, ans);
                board[row][j]='.'; // backtrack
            }
        }
    }

    public static List<String> saveBoard(char board[][]){
        List<String> temp = new ArrayList<>();

        for(int i=0; i<board.length; i++){
            temp.add(new String(board[i]));
        }

        return temp;
    }

    public static boolean isSafe(char board[][], int row, int col){
        // vertically upper column
        for(int i=row-1; i>=0; i--){
            if(board[i][col]=='Q'){
                return false;
            }
        }

        // upper left diagonal
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }

        // upper right diagonal
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }

        return true;
    }
}