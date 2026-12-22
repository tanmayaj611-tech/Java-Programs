import java.util.*;

public class calculatearea{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a length");
		int length = sc.nextInt();
		
		System.out.println("Enter a Breadth");
		int Breadth = sc.nextInt();
		
		int Area = length*Breadth;
		
		System.out.println("Area ="+Area);
	}
}