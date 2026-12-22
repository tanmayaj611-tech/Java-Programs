import java.util.*;
public class operation{
	
	public static void main(String args[]){
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number1");
		int number1 = sc.nextInt();
		System.out.println("Enter a number1");
		int number2 = sc.nextInt();
		
		int Addition = number1+number2;
		int Subtraction = number1-number2;
		int Multiplication = number1*number2;
		int Division = number1/number2;
		int Moduls;
		System.out.println(Addition);
		System.out.println(Subtraction);
		System.out.println(Multiplication);
		System.out.println(Division);
		System.out.println(Moduls = number1%number2);
	}
}