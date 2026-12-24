import java.util.*;
//import math.lib;

public class quadratic{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		int a,b,c;
		
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		double d= Math.pow(b,2) - (4 * (a*c));
		double x= ((-b) + (Math.sqrt(d)))/(2*a);
		double x1= ((-b) - (Math.sqrt(d)))/(2*a);
		if(d>0){
			System.out.println("Root 1 : "+x);
			System.out.println("Root 2 : "+x1);
		}
		else{
			System.out.println("Not find the root");
		}
	}
}