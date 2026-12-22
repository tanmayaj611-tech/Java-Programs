import java.util.*;
public class chef2{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the initial volume of T.V :");
		int xx = sc.nextInt();
		
		System.out.println("Enter the volume you want :");
		int yy = sc.nextInt();
		
		System.out.println(xx<yy ? "Increase the volume by :"+(yy-xx) : "Decrease the volume by :"+(xx-yy));
		
	}
}