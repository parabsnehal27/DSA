import java.util.*;

public class Mainp {
    
    public static void sum(int[] arr,int target){
        
        int left=0;
        int right=arr.length-1;
        
        while(left<right){
            
            int sum=arr[left]+arr[right];
            if(sum==target){
                System.out.println(arr[left]+" "+arr[right]);
                left++;
                right--;
                
            }
            
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }
        }
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {2, 4, 5, 7, 9, 11, 15};
        int target = 16;
        
        sum(arr,target);
    }
}