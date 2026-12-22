import java.util.*;
public class chef3{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		double currunt_ammount = 120.00;
		
		System.out.println("Enter the Amount you want : ");
		int amount = sc.nextInt();
		
		
		System.out.println((amount%5==0) ?(amount<currunt_ammount)? "Successful Transaction"+(currunt_ammount-amount-0.50):"insufficient amount" :"amount is not divisible of 5");
	}
}