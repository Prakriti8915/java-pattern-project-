import java.util.Scanner;
public class Main
{
	
	public static void main(String[] args)
	 {
		Scanner sc = new Scanner(System.in);
		int a,b;
		String st;
		System.out.println("Enter a string:");
		st = sc.nextLine();
		System.out.println("The pattern:");
		for(a=1; a<=st.length(); a++)
		{
			System.out.println(st.substring(0,a));
		}
		
	
	}
}
