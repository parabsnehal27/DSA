import java.util.*;

public class SumOfMatrix {
    
    public static void sum(int[][] arr){
        
        
        for(int i=0;i<arr.length;i++){
            int sum=0;
            
            for(int j=0;j<arr[0].length;j++){
                sum+=arr[i][j];
            }
            System.out.println(sum);
        }
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[][] arr = {
        {1, 2, 3},
        {4, 5, 6},
        {7, 8, 9}
        };
        sum(arr);
    }
}