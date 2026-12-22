import java.util.*;

public class groupenroll{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		int kk = 100;
		
		System.out.println("Enter the already Enroll to class : ");
		int mm =sc.nextInt();
		
		System.out.println("Enter the new student to enter the class : ");
		int xx =sc.nextInt();
		
		System.out.println(kk-mm>xx ? "YES" : "NO");
	}
}