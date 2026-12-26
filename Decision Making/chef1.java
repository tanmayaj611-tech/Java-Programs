import java.util.*;
public class chef1{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the First cab charge : ");
		 int xx = sc.nextInt();
		 
		 System.out.println("Enter the Second cab charge : ");
		 int yy = sc.nextInt();
		 
		 if(xx < yy){
			 System.out.println("First Cab");
		 }
		 else if(xx==yy){
			 System.out.println("Both are same any you want to choose the cab");
		 }
		 else{
			 System.out.println("Second Cab");
		 }
	}
}