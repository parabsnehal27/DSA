import java.util.*;

public class SortArrayEachPass {

  public static void sort(int[] arr){
    for(int i=0;i<arr.length-1;i++){
      
      for(int j=0;j<arr.length-i-1;j++){
          if(arr[j+1]<arr[j]){
            int temp=arr[j+1];
            arr[j+1]=arr[j];
            arr[j]=temp;

          }
          
      }
      System.out.print("pass "+(i+1)+ ": ");

      for(int j=0;j<arr.length;j++){
        
        System.out.print(" "+arr[j]+" ");
      }
      System.out.println();
     
    }
  }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      int[] arr = {4, 3, 2, 1};

      sort(arr);
    }
}