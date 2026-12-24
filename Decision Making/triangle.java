import java.util.*;
public class triangle{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Angle 1 : ");
		int a =sc.nextInt();
		
		System.out.println("Enter the Angle 2 : ");
		int b =sc.nextInt();
		
		System.out.println("Enter the Angle 3 : ");
		int c =sc.nextInt();
		
		if(180 == a+b+c){
			System.out.println("It is Triangle");
		}
		else{
			System.out.println("It is not a Triangle");
		}
	}
}