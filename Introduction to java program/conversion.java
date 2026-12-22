import java.util.*;
public class conversion{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Centimeter = ");
		int centimeter = sc.nextInt();
		
		float meter = centimeter/100f;
		float kilometer = centimeter/100000f;
		
		System.out.println("Meter = "+meter);
		System.out.println("Kilometer = "+kilometer);
	}
}