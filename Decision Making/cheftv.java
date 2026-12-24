import java.util.*;
public class cheftv
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("current TV volume : ");
		int xx = sc.nextInt();
		
		System.out.println("Volume to change");
		int yy = sc.nextInt();
		
		if(xx>yy)
		{
			System.out.println("Increase the Volume"+(xx+yy));
		}
		else
		{
			System.out.println("decrease the Volume"+(xx-yy));
		}
	}
}