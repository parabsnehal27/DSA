import java.util.*;

public class CountvowelsConsonants {
    
    public static void count(String str){
        
        int vowels=0;
        int Consonants=0;
        
        for(int i=0;i<str.length();i++){
            
            str=str.toLowerCase();
            if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' ||str.charAt(i)=='o' || str.charAt(i)=='u'){
                vowels++;
            }
            else{
                Consonants++;
            }
        }
        
        System.out.println("vowels "+vowels+" "+"\nConsonants "+Consonants);
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      count("programming");
    }
}