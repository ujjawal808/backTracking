public class gridWays {
    public static int calWays(int i,int j,int n,int m){
        // Base case
        if(i==n-1 && j==m-1){
            return 1;
        }
        else if(i==n|| j==n){//This is for boundary cross condn.
            return 0;
        }
        int w1=calWays(i, j+1, nn, m);//for right.
        int w2=calWays(i+1, j, n, m);//for left.
        return w1+w2;
        
    }
    public static void main(String args[]){
        int n=3,m=4;
       System.out.println(calWays(0, 0, n, m));

    }
    
}
