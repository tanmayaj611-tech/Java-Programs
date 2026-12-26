import java.util.*;
public class AccBal{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Amount balance : ");
		double amount_balance = sc.nextDouble();
		
		System.out.println("Enter the Amount : ");
		int amount = sc.nextInt();
		
		if(amount <= amount_balance && amount%5 == 0){
			System.out.println("Successful Transaction"+(amount_balance-amount-0.50));
		}
		else if(amount>amount_balance){
			System.out.println("Insufficient Funds");
		}
		else{
			 System.out.println( "Incorrect Withdrawal Amount (not multiple of 5)");
		}
	}
}