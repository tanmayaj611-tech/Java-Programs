import java.util.*;
public class circle{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Radius");
		int r = sc.nextInt();
		
		int diameter=2*r;
		double area=3.14*r*r;
		double circumference=2*3.14*r;
		
		System.out.println("Diameter = "+diameter);
		System.out.println("Area = "+area);
		System.out.println("Circumference = "+circumference);
	}
}