import java.util.*;

public class CountWord {
    
    public static void count(String str){
        
        String[] str1=str.split(" ");
        
        System.out.println("Total worlds: "+str1.length);
        
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      String str = "Java is easy to learn";
      
      count(str);
    }
}