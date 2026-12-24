import java.util.*;
public class vowel{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the charater : ");
		char ch = sc.nextLine().charAt(0);
		
		if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
			System.out.println("It is a Vowel");
		}
		else{
			System.out.println("It is not a Vowel");
		}
	}
}