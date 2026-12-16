import java.util.*;

public class MajorityElement {
    
    public static void majority(int[] arr){
        
        HashMap<Integer,Integer> map=new HashMap<>();
        
        for(int i=0;i<arr.length;i++){
            
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            
            int key=entry.getKey();
            int value=entry.getValue();
            
            if(value > arr.length/2){
                System.out.println(key);
            }
        }
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr = {2, 2, 1, 1, 2, 1, 1, 2, 1};
      majority(arr);
    }
}