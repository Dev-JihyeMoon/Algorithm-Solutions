import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int year = scan.nextInt();
		//서기 연도 = 불교연도 - 543
		int buddhistYear = 543;
		
		int swap = year - buddhistYear;
		
		System.out.print(swap);
	}
}