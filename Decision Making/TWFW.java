import java.util.*;
public class TWFW{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Total number of vehicle : ");
		int v = sc.nextInt();
		
		System.out.println("Total number of wheels : ");
		int w = sc.nextInt();
		
		int FW = (w-(2*v))/2;
		int TW = (v-FW);
		
		System.out.println("Four Wheeler : "+FW);
		System.out.println("Two Wheeler : "+TW);
		
	}
}