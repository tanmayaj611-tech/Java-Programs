import java.util.*;
public class WM{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the weight : ");
		int w = sc.nextInt();
		
		if(w>0 && w<=2000){
			System.out.println("Estimate Time is 25 min");
		}
		
		else if(w>=2001 && w<4000){
			System.out.println("Estimate Time is 35 min");
		}
		
		else if(w>4000 && w<=7000){
			System.out.println("Estimate Time is 45 min");
		}
		
		else if(w>7000){
			System.out.println("OVERLOADED");
		}
		
		else{
			System.out.println("Estimate Time is 0 min");
		}
	}
}