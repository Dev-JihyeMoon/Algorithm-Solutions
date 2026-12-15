import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int total = scan.nextInt(), count = scan.nextInt();
		int sum = 0;
		int price,  number;
		
		for(int i=0; i<count; i++) {
			price = scan.nextInt();
			number = scan.nextInt();
			
			sum += price*number;
		}
		
		if(total == sum)
			System.out.println("Yes");
		else 
			System.out.println("No");
	}
}