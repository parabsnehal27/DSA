import java.util.*;

public class IsSorted {
    
    public static boolean sort(int[] arr){
        
        for(int i=0;i<arr.length-1;i++){
            
            if(arr[i+1]<arr[i]){
                return false;
            }
        }
        
        return true;
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {2, 4, 6, 8, 10};
      System.out.println(sort(arr));
    }
}