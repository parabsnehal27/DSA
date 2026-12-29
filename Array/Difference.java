import java.util.*;

public class Difference {
    
    public static void difference(int[] arr){
        
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                
                if(arr[j]>arr[j+1]){
                    
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        int min=arr[0];
        int max=arr[arr.length-1];
        
        int diff=max-min;
        System.out.println(min+" "+max);
        System.out.println("difference between min and max is "+diff);
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {12, 5, 8, 20, 3};
      difference(arr);
    }
}