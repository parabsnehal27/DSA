import java.util.*;

public class PairDifference {
    
    public static void difference(int[] arr,int target){
        
        for(int i=0;i<arr.length-1;i++){
            
            if(arr[i+1]-arr[i]==target){
                System.out.println("diiference is "+target);
                
                break;
            }
        }   
        
    
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {1, 3, 5, 8, 10};
        int target = 2;
        
        difference(arr,target);
    }
}