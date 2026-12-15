import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		String[] input = br.readLine().split(" ");
		
		String N = input[0];
		int B = Integer.parseInt(input[1]);
		
		int temp = 1, sum = 0;
		
		for(int i=N.length()-1; i>=0; i--) {
			char now = N.charAt(i);
			
			if('A' <= now && now <= 'Z') {
				sum += (now - 'A' + 10) * temp;
			} else {
				sum += (now - '0') * temp;
			}
			
			temp *= B;
		}
		
		System.out.print(sum);
		
		br.close();
	}
}