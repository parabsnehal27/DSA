import java.util.*;

public class SelectionSortDecending {
    
    public static void descending(int[] arr){
        
        for(int i=0;i<arr.length-1;i++){
            int minindex=i;
            
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>arr[minindex]){
                    minindex=j;
                }
            }
            
            if(minindex!=i){
                int temp=arr[i];
                arr[i]=arr[minindex];
                arr[minindex]=temp;
            }
        }
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr={15,8,23,4,42};
      
      descending(arr);
      
      System.out.println(Arrays.toString(arr));
    }
}