import java.util.*;
public class JAR{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		int N = 10;
		int K = 5;
		
		System.out.println("Enter the candies : ");
		int M = sc.nextInt();
		
		if(M==0 && M>K){
			System.out.println("Invalid Input");
		}
		else{
			System.out.println("NUMBER OF CANDIES SOLD : "+M);
			System.out.println(" NUMBER OF CANDIES AVAILABLE : "+(N-M));
		}
	}
}