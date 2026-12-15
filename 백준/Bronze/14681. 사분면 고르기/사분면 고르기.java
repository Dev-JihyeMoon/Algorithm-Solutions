import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int x = scan.nextInt(), y = scan.nextInt();
		
		scan.close();
		
		if(x > 0) { //1 or 4
			if(y > 0) System.out.print(1); // +x, +y
			else  System.out.print(4);     // +x, -y
		} else { //2 or 3
			if(y > 0) System.out.print(2); // -x, +y
			else  System.out.print(3);     // -x, -y
		}
		
	}
}