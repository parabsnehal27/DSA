import java.util.*;

public class SortKElement {
    
    public static void sort(int[] arr,int k){
        
        for(int i=0;i<k;i++){
            int minindex=i;
            
            for(int j=i+1;j<k;j++){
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
        
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {8, 5, 2, 9, 1, 6};
int k = 4;

sort(arr,k);
    }
}