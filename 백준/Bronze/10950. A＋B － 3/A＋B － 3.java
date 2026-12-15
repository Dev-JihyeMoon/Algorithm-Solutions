import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int t = scan.nextInt();
		int[] sum = new int[t];
		
		for(int i=0;i<t;i++) {
			int a = scan.nextInt(), b = scan.nextInt();
			
			sum[i] = a+b;
		}
		
		for(int i:sum) {
			System.out.println(i);
		}
		
	}
}