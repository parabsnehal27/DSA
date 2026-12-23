import java.util.*;

public class InsertionSort {
    
    public static void sort(int[] arr){
        
        for(int i=1;i<arr.length;i++){
            
            int j=i-1;
            int key=arr[i];
            
            while(j>=0 && arr[j]>key){
                
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        
        System.out.println("Sorted Array :"+Arrays.toString(arr));
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {29, 10, 14, 37, 13};
      sort(arr);
    }
}