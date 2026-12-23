import java.util.*;

public class MergeSorting {
    
    public static void merge(int[] arr1,int[] arr2,int[] arr3){
        
        int[] temp=new int[arr1.length+arr2.length+arr3.length];
        
        int i=0;
        int j=0;
        int k=0;
        
        int n=0;
        
        while(i<arr1.length && j<arr2.length && k<arr3.length){
            
            if(arr1[i]<arr2[j] && arr1[i]<arr3[k]){
                temp[n]=arr1[i];
                i++;
            }
            else if(arr2[j]<arr1[i] && arr2[j]<arr3[k]){
                temp[n]=arr2[j];
                j++;
            }
            else{
                temp[n]=arr3[k];
                k++;
            }
            n++;
        }
        
        while(i<arr1.length){
            temp[n]=arr1[i];
            i++;
            n++;
        }
        
        while(j<arr2.length){
            temp[n]=arr2[j];
            j++;
            n++;
        }
        
        while(k<arr3.length){
            temp[n]=arr3[k];
            n++;
            k++;
        }
        
        System.out.println(Arrays.toString(temp));
        
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr1 = {1, 5, 9};
        int[] arr2 = {2, 6, 10};
        int[] arr3 = {3, 7, 11};
        
        merge(arr1,arr2,arr3);
    }
}