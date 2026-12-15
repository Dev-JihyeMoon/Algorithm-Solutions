import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int hour = scan.nextInt(), minute = scan.nextInt();
		
		scan.close();
		
		minute -= 45;
		
		if(minute < 0) {
			hour -= 1;
			minute = 60 - (minute * -1);
			if(hour < 0) {
				hour = 24 - (hour * -1);
			}
		}
		
		System.out.print(hour+" "+minute);
	}
}