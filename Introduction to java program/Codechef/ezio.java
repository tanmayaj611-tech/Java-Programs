import java.util.*;
public class ezio{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number she manipulate : ");
		int m1 =sc.nextInt();

		System.out.println("Enter the number she not manipulate : ");
		int m2 =sc.nextInt();
		
		System.out.println(m1>m2 ? "NO" : "YES");
	}
}