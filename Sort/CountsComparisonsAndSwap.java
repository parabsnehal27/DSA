import java.util.*;

public class CountsComparisonsAndSwap {
    
    public static void sort(int[] arr){
        int count=0;
        int total=0;
        for(int i=0;i<arr.length;i++){
            int minindex=i;
            for(int j=i+1;j<arr.length;j++){
                count++;
                if(arr[j]<arr[minindex]){
                    minindex=j;
                }
            }
            
            if(minindex != i){
                total++;
                int temp=arr[i];
                arr[i]=arr[minindex];
                arr[minindex]=temp;
            }
        }
        System.out.println("Sorted Array :"+Arrays.toString(arr));
        System.out.println("Total comparison :"+count+"\nTotal Swap :"+total);
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {64, 25, 12, 22, 11};
      sort(arr);
    }
}