import java.util.*;

public class SortString {

  public static void sort(String[] arr){

    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr.length-i-1;j++){

        if(arr[j].compareTo(arr[j+1])>0){
          String temp=arr[j+1];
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

      String[] arr = {"Rahul", "Priya", "Amit", "Snehal", "Neha"};
      sort(arr);
    }
}