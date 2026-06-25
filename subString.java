 import java.util.*;
 public class subString {
    public static void printSubsets(String str,int i,String ans){
        // Base case
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("Null");
            }
            else{
           System.out.println(ans);
            }
           return;
            
        }
        // Recrusive fun.
        // yes choice-->
        printSubsets(str,i+1,ans+str.charAt( i));
        // No choice
        printSubsets(str,i+1,ans);


    }
    public static void main(String args[]){
        String str="abc";
        printSubsets(str,0,"");
    }
    
}
