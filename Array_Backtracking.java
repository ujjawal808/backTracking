// First we have to make a array with exmpty value then add value during recursice call
// then at reutring time we decrease thew value by-2
import java.util.*;
public class Array_Backtracking{
    public static void  changeArray(int arr[],int i,int val){
        // Base case.
        if(i==arr.length){
            printArray(arr);
            return;
        }
        // Recursion
       
        arr[i]=val; // first assign the orgn value
        changeArray(arr, i+1, val+1);//func call step.
        // 
        arr[i]=arr[i]-2;//Backtracking step.


    }
    public static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + "  ");
        }
        System.out.println(" ");
    }
    public static void main(String args[]){
        int arr[]=new int[5];
        changeArray(arr, 0,1);
        printArray(arr);
    }
}
// T.C is O(n)