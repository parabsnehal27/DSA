import java.util.*;

public class Frequence {
    
    public static void count(String str){
        
        HashMap<Character,Integer> map=new HashMap<>();
        
        for(int i=0;i<str.length()-1;i++){
            
            char ch=str.charAt(i);
            
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        
        for(HashMap.Entry<Character,Integer> entry : map.entrySet()){
            char key=entry.getKey();
            int value=entry.getValue();
            
            System.out.println(key+" "+value);
        }
    }
    
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      count("programming");
    }
}