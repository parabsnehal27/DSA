import java.util.*;

public class ComparisonSwaps {

  public static void sort(int[] arr){
    int count =0;
    int swap=0;
    for(int i=0;i<arr.length-1;i++){
      
      for(int j=0;j<arr.length-i-1;j++){
        count++;
          if(arr[j+1]<arr[j]){
            
            int temp=arr[j+1];
            arr[j+1]=arr[j];
            arr[j]=temp;
            swap++;
          }
          
      }
     
    }
    System.out.print("Sorted Array: ");
    for(int i=0;i<arr.length;i++){

      System.out.print( arr[i]+" ");
    }
    System.out.println("\nTotal comparisons:"+count);
    System.out.println("Total swaps:"+swap);
  }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      int[] arr = {5, 1, 4, 2, 8};

      sort(arr);
    }
}