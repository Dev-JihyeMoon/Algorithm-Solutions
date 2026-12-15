import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		long a = scan.nextLong(), b = scan.nextLong(), c = scan.nextLong();
		long sum = a+b+c;
		
		scan.close();
		
		System.out.println(sum);
	}
}