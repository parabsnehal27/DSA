import java.util.*;

public class MergeTwoArray {
    
    public static void sort(int[] arr,int[] arr1){
        
        int[] merge=new int[arr.length+arr1.length];
        int i=0;
        int j=0;
        
        int k=0;
        
        while(i<arr.length && j<arr1.length){
            
            if(arr[i]<arr1[j]){
                merge[k]=arr[i];
                i++;
            }
            
            else{
                merge[k]=arr1[j];
                j++;
            }
            k++;
        }
        
        while(i<arr.length){
            merge[k]=arr[i];
            i++;
            k++;
        }
        
        while(j<arr1.length){
            merge[k]=arr1[j];
            j++;
            k++;
        }
        
        System.out.println(Arrays.toString(merge));
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
        int[] arr1 = {2, 5, 8, 12};
        int[] arr2 = {1, 3, 7};
        
        sort(arr1,arr2);
    }
}