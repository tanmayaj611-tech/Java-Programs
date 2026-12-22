import java.util.*;
public class chef1{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter The First Cab Service price");
		int x = sc.nextInt();
		
		System.out.println("Enter The Second Cab  price");
		int y = sc.nextInt();
		
		System.out.println((x<y) ? "First" : x>y ? "Second" :"Any" );
	}
}