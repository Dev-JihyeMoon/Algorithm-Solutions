import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int a = scan.nextInt(), b = scan.nextInt();
		int[] muls = new int[4];
		
		scan.close();
		
		muls[0] = (b%10) * a;
		muls[1] = (b%100/10) * a;
		muls[2] = (b/100) * a;
		muls[3] = a*b;
		
		for(int i:muls) {
			System.out.println(i);
		}		
	}
}