import java.util.*;

public class Sort {
    
    public static void sort(String[] arr){
        
        for(int i=1;i<arr.length;i++){
            
            int j=i-1;
            String key=arr[i];
            
            while(j>=0 && arr[j].compareTo(key)>0){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      String[] arr = {"Rahul", "Priya", "Amit", "Snehal", "Neha"};
      
      sort(arr);
    }
}