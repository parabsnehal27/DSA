import java.util.*;

public class Main {

  public static boolean palin(int[] arr){

    int i=0;
    boolean palin=true;
    int j=arr.length-1;

    while( i<j ){

        if(arr[i]!=arr[j]){
            palin=false;
            break;          
        }
        i++;
        j--;
    }
    return palin;

  }
    public static void main(String[] args) {
      System.out.println("Hello, World!");

      int[] arr={1,2,3,2,1};

      boolean palin=palin(arr);

      if(palin==true){
        System.out.println("palindrome");
      }
      else{
        System.out.println("not palindrome ");
      }
    }
}