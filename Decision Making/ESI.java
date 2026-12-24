import java.util.*;
public class ESI{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the side 1 : ");
		int a =sc.nextInt();
		
		System.out.println("Enter the side 2 : ");
		int b =sc.nextInt();
		
		System.out.println("Enter the side 3 : ");
		int c =sc.nextInt();
		
		if(a==b && b==c && a==c){
			System.out.println("It is a Equilateral");
		}
		else if(a==b || b==c || a==c){
			System.out.println("It is a Isosceles");
		}
		else{
			System.out.println("It is a scalene");
		}
	}
}