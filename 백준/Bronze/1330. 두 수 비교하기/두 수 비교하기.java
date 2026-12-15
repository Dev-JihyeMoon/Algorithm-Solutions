import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int a, b;
		String[] sign = {">", "<"};
		String output = "==";
		
		a = scan.nextInt();
		b = scan.nextInt();
		
		if(a > b) {
			output = sign[0];
		} else if (a < b) {
			output = sign[1];
		}
		
		System.out.print(output);
		
	}
}