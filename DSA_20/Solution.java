import java.util.ArrayList;
import java.util.List;

class Solution {
    // public static boolean issafe(int row, int col, char [][] board){
    //     // horizontal
    //     for(int j=0; j<col; j++){
    //         if(board[row][col]=='Q'){
    //             return false;
    //         }
    //     }

    //     // vartical
    //     for(int i=0; i<board.length; i++){
    //         if(board[i][col]=='Q'){
    //             return false;
    //         }
    //     }

    //     // upper left
    //     int r=row;
    //     for(int c=col; c>=0 && r>=0; c--,r--){
    //          if(board[r][c]=='Q'){
    //             return false;
    //         }
    //     }

    //     // upper right
    //     r =row;
    //      for(int c=col; c<board.length  && r>=0; c++,r--){
    //          if(board[r][c]=='Q'){
    //             return false;
    //         }
    //     }

    //     // lower left
    //     r=row;
    //       for(int c=col; c>=0  && r<board.length; c--,r++){
    //          if(board[r][c]=='Q'){
    //             return false;
    //         }
    //     }
    //     // lower right
    //     for(int c=col; c<board.length  && r<board.length; c++,r++){
    //          if(board[r][c]=='Q'){
    //             return false;
    //         }
    //     }
    //     return true;


    // }
    public static boolean issafe(int row, int col, char[][] board) {

    // Horizontal - Left
    for (int j = 0; j < col; j++) {
        if (board[row][j] == 'Q') {
            return false;
        }
    }

    // Vertical - Upper
    for (int i = 0; i < row; i++) {
        if (board[i][col] == 'Q') {
            return false;
        }
    }

    // Upper Left Diagonal
    int r = row;
    for (int c = col; c >= 0 && r >= 0; c--, r--) {
        if (board[r][c] == 'Q') {
            return false;
        }
    }

    // Upper Right Diagonal
    r = row;
    for (int c = col; c < board.length && r >= 0; c++, r--) {
        if (board[r][c] == 'Q') {
            return false;
        }
    }

    // Lower Left Diagonal
    r = row;
    for (int c = col; c >= 0 && r < board.length; c--, r++) {
        if (board[r][c] == 'Q') {
            return false;
        }
    }

    return true;
}

    public static void saveboard(char[][] board, List<List<String>> AllBoard) {
        String row = "";
        List<String> newBoard = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            row = "";
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'Q') {
                    row += 'Q';
                } else {
                    row += '.';
                }
            }
            newBoard.add(row);
        }
        AllBoard.add(newBoard);
    }

    public static void helper(char[][] board, List<List<String>> AllBoard, int col) {
        if (col == board.length) {
            saveboard(board, AllBoard);
            return;
        }
        for (int row = 0; row < board.length; row++) {

            if (issafe(row, col, board)) {
                board[row][col] = 'Q';
                helper(board, AllBoard, col + 1);
                board[row][col] = '.';
            }

        }
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> AllBoard = new ArrayList<>();
        char[][] board = new char[n][n];

        helper(board, AllBoard, 0);
        return AllBoard;

    }

    public static void main(String[] args) {
        int n = 4;
         Solution obj = new Solution();
        
        List<List<String>> res =obj.solveNQueens(n);
        System.out.println(res);
    }
}