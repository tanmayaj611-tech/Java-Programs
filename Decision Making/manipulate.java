import java.util.*;
public class manipulate{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the How much guard she manipulate : ");
		
		int xx=sc.nextInt();
		System.out.println("Enter the How much guard she not manipulate : ");
		int yy=sc.nextInt();
		
		if(xx>=yy){
			System.out.println("she can manipulate");
		}
		else{
			System.out.println("she can't manipulate");
		}
	}
}