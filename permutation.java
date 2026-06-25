public class permutation {
    static int count=0;
    public static void findCombination(String str,String ans){
       
        //    Base case.
        if(str.length()==0){
            System.out.println(ans);
            count++;
            return;
        }
       
        for(int i=0;i<str.length();i++){
            //"abcde"->"ab"+"de"="abde";
            char curr=str.charAt(i);
             String newStr=str.substring(0,i)+str.substring(i+1,str.length());
             findCombination(newStr,ans+curr);
            

        }
    }
    public static  void main(String args[]){
        String str="abc";
        findCombination(str,"");
         System.out.println("Total permutations: " + count);
       
    }
    
}
// 🛠 How It Works-->
// Global counter  
// static int count = 0; keeps track of how many permutations are generated.

// Base case  
// When str.length() == 0, it means all characters have been used.

// Print the current ans (one complete permutation).

// Increment count.

// Recursive case  
// Loop through each character in str:

// Pick curr = str.charAt(i).

// Remove it from the string:
// String newStr = str.substring(0, i) + str.substring(i + 1);
// Recurse with the smaller string and add curr to the growing answer.

// Main method  
// Starts recursion with the full string "abc" and an empty answer "".
// After recursion finishes, prints the total count.

