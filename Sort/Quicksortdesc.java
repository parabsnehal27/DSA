import java.util.*;

public class Quicksortdesc {
    
    public static void quicksort(int[] arr,int low,int high){
        
        if(low>=high){
            return ;
        }
        
        int pivotindex=partition(arr,low,high);
        
        quicksort(arr,low,pivotindex-1);
        quicksort(arr,pivotindex+1,high);
        
    }
    
    public static int partition(int[] arr,int low,int high){
        
        int pivot=arr[low];
        
        int i=low;
        
        for(int j=low+1;j<=high;j++){
            if(arr[j]>pivot){
                
                i++;
                
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        
        int temp=arr[i];
        arr[i]=arr[low];
        arr[low]=temp;
        
        return i;
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {15, 3, 12, 8, 20, 6};
      quicksort(arr,0,arr.length-1);
      
      System.out.println(Arrays.toString(arr));
    }
}