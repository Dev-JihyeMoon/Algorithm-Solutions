import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int sizeInput = scan.nextInt();
		
		for(int i=0; i<sizeInput; i=i+4) {
			System.out.print("long ");
		}

		System.out.print("int");
		
	}
}