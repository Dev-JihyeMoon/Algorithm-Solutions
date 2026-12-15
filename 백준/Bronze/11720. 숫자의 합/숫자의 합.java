import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int num = Integer.parseInt(br.readLine());
		int sum=0;
			
		String input = br.readLine();
		
		for(int i=0; i< num; i++) {
			int a = input.charAt(i);
			sum+=a-48;
		}
		
		System.out.print(sum);
	}
}
