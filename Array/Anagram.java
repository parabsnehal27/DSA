import java.util.*;

public class Anagram {
    
    public static boolean anagram(String str,String str2){
        
        HashMap<Character,Integer> map=new HashMap<>();
        
        if(str.length()!=str2.length()){
            return false;
        }
        
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
            
        }
        for(int i=0;i<str2.length();i++){
            char ch=str2.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)-1);
        }
        
        for(Map.Entry<Character,Integer> entry:map.entrySet()){
            int value=entry.getValue();
            
            if(value!=1){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println("Hello, World!");
      
        String s1 = "listen";
        String s2 = "silent";

        System.out.println(anagram(s1,s2));
    }
}