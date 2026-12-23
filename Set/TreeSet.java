import java.util.*;

public class TreeSet {

    public static void treeset(int[] arr) {

        TreeSet<Integer> set = new TreeSet<>();
        int count = 0;

        // Write your logic here
        
        for(int i=0;i<arr.length;i++){
            if(!set.add(arr[i])){
                count++;
            }
        }
        
        System.out.print("unique Elements :");
        for(int num : set){
            System.out.print(num+" ");
        }
        
        System.out.println("\nsmallest element :"+set.first());
        
        System.out.println("largest element :"+set.last());
        
        System.out.println("Higher than 30 :"+set.higher(30));
        
        System.out.println("Lower that 30 :"+set.lower(30));
        
        System.out.println("Desending order :"+set.descendingSet());
        
        System.out.println("Dupliactes :"+count);
        
        
        
    }

    public static void main(String[] args) {

        int[] arr = {40, 10, 30, 20, 40, 50, 10, 60};
        treeset(arr);
    }
}