import java.util.*;

public class PalindromeString {
    
    public static void palindrome(String str){
        
        String rev="";
        
        for(int i=str.length()-1;i>=0;i--){
            
            rev+=str.charAt(i);
        }
        
        if(str.equals(rev)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      palindrome("madam");
    }
}