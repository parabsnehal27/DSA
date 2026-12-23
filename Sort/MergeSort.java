import java.util.*;

public class MergeSort {
    
    public static void mergeSort(int[] arr,int start,int end){
        
        if(start>=end){
            return ;
        }
        
        int mid=start+(end-start)/2;
        
        mergeSort(arr,start,mid);
        mergeSort(arr,mid+1,end);
        
        merge(arr,start,mid,end);
        
    }
    
    public static void merge(int[] arr,int start,int mid,int end){
        
        int[] temp=new int[end-start+1];
        int i=start;
        int j=mid+1;
        
        int k=0;
        
        while(i<=mid && j<=end){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
                
            }
            k++;
        }
        
        while(i<=mid){
            temp[k]=arr[i];
            i++;
            k++;
        }
        
        while(j<=end){
            temp[k]=arr[j];
            j++;
            k++;
            
        }
        
        for(int idx=0;idx<temp.length;idx++){
            arr[start+idx]=temp[idx];
        }
        
    }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      
      int[] arr={3,9,5,1,8};
      
      mergeSort(arr,0,arr.length-1);
      
        System.out.println(Arrays.toString(arr));
    }
}