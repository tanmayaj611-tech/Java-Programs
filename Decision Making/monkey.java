import java.util.*;
public class monkey{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int mb,tbm,mp,tpm;
		
		System.out.println("Enter the Number of monkey in tree : ");
		int n = sc.nextInt();
		
		System.out.println("Enter the Number of banana give to each monkey : ");
		int k = sc.nextInt();
		
		System.out.println("Enter the Number of peanut give to each monkey : ");
		int j = sc.nextInt();
		
		System.out.println("Enter the Number of banana : ");
		int m = sc.nextInt();
		
		System.out.println("Enter the Number of peanut : ");
		int p = sc.nextInt();
		
		mb = (m/k);
		int mrb = (m%k);
		tbm = (n-mb);
		int tbrm = (tbm-mrb);
		mp = (p/j);
		int mrp = (p%j);
		tpm = (tbrm-mp);
		int tmt=(tpm-mrp);
		
		System.out.println("Number of Monkeys left on the tree : "+tmt);
	}
}