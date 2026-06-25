import java.util.*;
public class sodukuSolver{
    public static boolean isSafe(int soduku[][],int row,int colm,int digit){
        // for colm
        for(int i=0;i<9;i++){
            if(soduku[i][colm]==digit){
                return false;
            }
        }
        // for Row
        for(int j=0;j<9;j++){
            if(soduku[row][j]==digit){
                return false;
            }
        } 
        // for grid
        int sr=(row/3)*3;
        int sc=(colm/3)*3;
        for(int i=sr;i<sr+3;i++){
            for(int j=sc;j<sc+3;j++){
                if(soduku[i][j]==digit){
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean solverSoduku(int soduku[][],int row,int colm){
        // Base case
        if(row==9 && colm==0){
            return true;
        }
        int newRow=row,newColm=colm+1;
        if(colm+1==9){
            newRow=row+1;
            newColm=0;
        }
        if(soduku[row][colm]!=0){
            return solverSoduku(soduku,newRow,newColm);
        }
        for(int digit=1;digit<=9;digit++){
           if(isSafe(soduku,row,colm,digit)){
            soduku[row][colm]=digit;
           if(solverSoduku(soduku,newRow,colm)){//If soln. exists
            return true;
           }
            soduku[row][colm]=0;
           }
        }
        return false;
    }
        public static void printSoduku(int soduku[][]){
            for(int i=0;i<soduku.length;i++){
                for(int j=0;j<soduku.length;j++){
                    System.out.print(soduku[i][j]+" ");
                }
                System.out.println();
            }
        }
    
    public static void main(String args[]){
        int soduku[][]={
            {0,0,8,0,0,0,0,0,0},
            {4,9,0,1,5,7,0,0,2},
            {0,0,3,0,0,4,1,9,0},
            {1,8,5,0,6,0,0,2,0},
            {0,0,0,0,2,0,0,6,0},
            {9,6,0,4,0,5,3,0,0},
            {0,3,0,0,7,2,0,0,4},
            {0,4,9,0,3,0,0,5,7},
            {8,2,7,0,0,9,0,1,3},
        };
        if(solverSoduku(soduku,0,0)){
            System.out.println("Solution is exist");
            printSoduku(soduku);
        }
        else{
            System.out.println("Solution can't exists");
        }
    }
}