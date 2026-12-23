import java.util.*;

public class Sorting {
    
    public static void sort(int[] arr){
        
        int n=arr.length-1;
        int j=n-1;
        
        int key=arr[n];
        while(j>=0 && arr[j]>key){
            arr[j+1]=arr[j];
            j--;
        }
        
        arr[j+1]=key;
        
        System.out.println(Arrays.toString(arr));
        
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {35, 45, 60, 75, 90, 55};
      sort(arr);
    }
}