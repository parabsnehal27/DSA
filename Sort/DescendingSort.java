import java.util.*;

public class DescendingSort {

  public static void sort(int[] arr){

    for(int i=0;i<arr.length-1;i++){
      for(int j=0;j<arr.length-i-1;j++){
        if(arr[j+1]>arr[j]){
          int temp=arr[j+1];
          arr[j+1]=arr[j];
          arr[j]=temp;
        }
      }
    }

    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]+" ");
    }
  }
    public static void main(String[] args) {
      System.out.println("Hello, World!");

      int[] arr = {15, 8, 23, 4, 42};
      sort(arr);
    }
}