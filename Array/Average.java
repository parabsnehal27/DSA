import java.util.*;

public class Average {
    
    public static void avg(int[] arr){
       
       int sum=0;
       int count=0;
       int avg=0;
       
       for(int i=0;i<arr.length;i++){
           sum+=arr[i];
           avg=sum/arr.length;
       }
        for(int i=0;i<arr.length;i++){
            if(arr[i]>avg){
                count++;
            }
        }
        System.out.println("Average "+avg);
        System.out.println("Count "+count);
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {10, 20, 30, 40, 50};
      avg(arr);
    }
}