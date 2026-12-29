import java.util.*;

public class ReverseWord {
    
    public static void reverse(String str){
        
        String[] arr=str.split(" ");
        
        int i=0;
        int j=arr.length-1;
        
        while(i<=j){
            String temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            
            i++;
            j--;
        }
        
        System.out.println(Arrays.toString(arr));
        
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      String str = "Java is easy to learn";
      reverse(str);
    }
}