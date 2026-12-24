import java.util.*;
public class anglecheck{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Angle 1 : ");
		int a =sc.nextInt();
		
		System.out.println("Enter the Angle 2 : ");
		int b =sc.nextInt();
		
		//System.out.println("Enter the Angle 3 : ");
		//int c =sc.nextInt();
		
		System.out.println("Third Angle is : "+(180-(a+b)));
	}
}