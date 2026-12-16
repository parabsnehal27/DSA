import java.util.*;

public class RemoveDuplicate {
    
    public static void remove(int[] arr){
        
        HashSet<Integer> set=new HashSet<>();
        
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        
        for(int num:set){
            System.out.print(num+" ");
        }
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {1, 1, 2, 2, 3, 4, 4};
      
      remove(arr);
    }
}