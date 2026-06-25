public class n_Queens {
    public static boolean isSafe(char board[][],int rows,int colm){
        // Vertical up.[Row-1;colm same]
        for(int i=rows-1;i>=0;i--){
            if(board[i][colm]=='Q'){
                return false;
            }
        }
        //Diagonally left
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
    public static void nQueens(char board[][],int rows){
        // Base case
        if(rows==board.length){
            printBoard(board);
            return;
        }
        // for colms
        for(int j=0;j<board.length;j++){
           if(isSafe(board,rows,j)){
            board[rows][j]='Q';//Sit the Queens
            nQueens(board, rows+1);//func call
            board[rows][j]='x';//Backtrack the Queens[Remove].
           }
        }
    }
        public static void printBoard(char board[][]){
             System.out.println("--------------Queens--------------");
            for(int i=0;i<board.length;i++){
                for(int j=0;j<board.length;j++){
                    System.out.print(board[i][j] + " ");
                }
                System.out.println(" ");
            
        }
    }
    public static void main(String args[]){
        int n=4;
       char board[][]=new char[n][n];
    //    Initialize
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
               board[i][j]='x';
            }
        }
        nQueens(board, 0);
        printBoard(board);
    }
    
}
