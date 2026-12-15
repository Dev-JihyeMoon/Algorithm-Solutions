import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int[] input = new int[3];
		int max=0, money = 0;
		
		for(int i=0; i<3;i++) {
			input[i] = scan.nextInt();
			
			if(max < input[i]) max = input[i];
		}
		
		if(input[0] == input[1] && input[0] == input[2])       
			money = 10000+input[0]*1000; //1등 상
		else if(input[0] == input[1] || input[0] == input[2])  
			money = 1000+input[0]*100;   //2등 상
		else if(input[1] == input[2])
			money = 1000+input[1]*100;   //2등 상
		else 
			money = max*100;             //3등 상
			
		System.out.print(money);
		
	}
}