import java.util.*;

public class KthSmallestElement {
    
    public static void sort(int[] arr,int k){
        
        if(k<=0 || k > arr.length){
            return ;
        }
        
        for(int i=0;i<k;i++){
            int minindex=i;
            
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minindex]){
                    minindex=j;
                }
            }
            
            if(minindex != i){
                int temp=arr[i];
                arr[i]=arr[minindex];
                arr[minindex]=temp;
            }
        }
        System.out.println(k+" th smallest element :"+arr[k-1]);
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        sort(arr,k);
    }
}