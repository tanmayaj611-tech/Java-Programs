import java.util.*;

public class CRED{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		int credit_score = 750;
		
		System.out.println("Enter the credit score : ");
		int x =sc.nextInt();
		
		System.out.println((x > credit_score) ? "YES" : (x == credit_score) ? "YES" : "NO");
	}
}