import java.util.*;
public class SimpileInterest{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Principal : ");
		int p = sc.nextInt();
		
		System.out.println("Enter the Time : ");
		int t = sc.nextInt();
		
		System.out.println("Enter the rate : ");
		double r = sc.nextDouble();
		
		double s = ((p*t*r)/100);
		
		System.out.println("Simple Interest is : "+s);
	}
}