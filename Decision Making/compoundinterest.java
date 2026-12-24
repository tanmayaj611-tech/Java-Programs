import java.util.*;
public class compoundinterest{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Principal : ");
		int p = sc.nextInt();
		
		System.out.println("Enter the Time : ");
		int t = sc.nextInt();
		
		System.out.println("Enter the rate : ");
		double r = sc.nextDouble();
		
		double s = (p*(Math.pow((1+(r/100)),t))-p);
		
		System.out.println("Simple Interest is : "+s);
	}
}