import java.util.*;

public class Merge {
    
    
    public static void merge(int[] arr1,int[] arr2){
        
        ArrayList<Integer> list=new ArrayList<>();
        
        int i=0;
        int j=0;
        int k=0;
        
        while(i<arr1.length && j<arr2.length){
            
            if(arr1[i] < arr2[j]){

                if(list.isEmpty() || list.get(list.size()-1) != arr1[i]){
                    list.add(arr1[i]);
                }
            
                i++;
            }
            else if(arr1[i]>arr2[j]){
                list.add(arr2[j]);
                j++;
                
            }
            else{
                list.add(arr1[i]);
                i++;
                j++;
            }
            k++;
        }
        
        while(i<arr1.length){
            list.add(arr1[i]);
            i++;
            k++;
        }
        
        while(j<arr2.length){
            list.add(arr2[j]);
            j++;
            k++;
        }
        
        System.out.println(list);
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
        int[] arr1 = {1, 2, 2, 4, 6};
        int[] arr2 = {2, 3, 4, 5, 6};
    
        merge(arr1,arr2);
    }
}