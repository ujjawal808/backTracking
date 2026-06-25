public class Queenspq {
    static int count=0;
    public static boolean isSafe(char board[][],int rows,int colm){
        // Vertical up
        for(int i=rows-1;i>=0;i--){
            if(board[i][colm]=='Q'){
                return false;
            }
        }
        // Diagonally left
        for(int i=rows-1,j=colm-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        // Diagonally right
        for(int i=rows-1,j=colm+1;i>=0 && j<board.length;i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;

    }
    public static void nqueens(char board[][],int rows){
        if(rows==board.length){
            printBoard(board);
            count++;
            return;
        }
            for(int j=0;j<board.length;j++){
                if(isSafe(board,rows,j)){
                    board[rows][j]='Q';
                    nqueens(board, rows+1);
                    board[rows][j]='.';

                }
            }
        }
            public static void printBoard(char board[][]){
                System.out.println("----Queens----");
                for(int i=0;i<board.length;i++){
                    for(int j=0;j<board.length;j++){
                        System.out.print(board[i][j]+" ");
                    }
                    System.out.println();
                }
            
        }
    public static void main(String args[]){
        int n=4;
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        nqueens(board, 0);
        printBoard(board);
        System.out.println("Total no. of ways are:= "+ count);

        
       

    }
    
}
