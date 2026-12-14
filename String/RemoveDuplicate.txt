import java.util.*;

public class RemoveDuplicate {
    
    public static void RemoveDuplicatechar(String str){
        
        HashSet<Character> set=new HashSet<>();
        
        for(int i=0;i<str.length()-1;i++){
            
            char ch=str.charAt(i);
            set.add(ch);
        }
        
        for(char ch: set){
            System.out.println(ch);
        }
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      RemoveDuplicatechar("programming");
    }
}