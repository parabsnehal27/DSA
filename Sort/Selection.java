import java.util.*;

public class Selection {
    
    public static void selection(int[] arr){
        
        for(int i=0;i<arr.length-1;i++){
            int minindex=i;
            
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minindex]){
                    minindex=j;
                }
            }
            
            if(minindex != i){
                int temp=arr[minindex];
                arr[minindex]=arr[i];
                arr[i]=temp;
            }
            System.out.println("pass "+(i+1)+Arrays.toString(arr));
        }
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr={29, 10, 14, 37, 13};
      selection(arr);
      
    }
}