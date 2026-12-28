import java.util.*;

public class Partition {
    
    public static int partition(int[] arr,int low,int high){
        
        int pivot=arr[high];
        System.out.println("Pivot :"+pivot);
        int i=low-1;
        
        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                
                i++;
                
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        
        int temp=arr[i+1];
        arr[i+1]=arr[high];
        arr[high]=temp;
        
        
        System.out.println(i+1);
        return i+1;
        
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {7, 2, 9, 4, 5};
      partition(arr,0,arr.length-1);
      
      System.out.println("Array :"+Arrays.toString(arr));
    }
}