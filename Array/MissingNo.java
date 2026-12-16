import java.util.*;

public class MissingNo {
    
    public static int missingnumber(int[] arr){
        
        int n=arr.length;
        int length=n*(n+1)/2;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        return (length-sum);
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr={3,0,1};
      int result=missingnumber(arr);
      
      System.out.println(result);
    }
}