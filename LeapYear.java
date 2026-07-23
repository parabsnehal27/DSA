package dsa;
import java.util.Scanner;

class LeapYear{

public static boolean isleapyear(int year){

	if(year%4==0){
		return true;
	}
	
	else if(year%400==0){
		return true;
	}
	
	else if( year%100==0){
		return false;
	}
	
	else{
		return false;
	}

}

public static void main(String args[]){

LeapYear ly=new LeapYear();
Scanner sc=new Scanner(System.in);
System.out.println("Enter Year");
int year=sc.nextInt();
boolean b=ly.isleapyear(year);
System.out.println(b);
}


}