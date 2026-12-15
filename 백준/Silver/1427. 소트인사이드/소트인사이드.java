import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		String n = br.readLine();
		int[] input = new int[n.length()];
		
		for(int i=0; i<n.length(); i++) {
			String now = String.valueOf(n.charAt(i));
			input[i] = Integer.parseInt(now);
		}
		
		for(int i=1; i<n.length(); i++) {
			for(int j=0; j < n.length()-i; j++) {
				if(input[j] < input[j+1]) {
					int swap = input[j];
					input[j] = input[j+1];
					input[j+1] = swap;
				}
			}
		}
		
		for(int i:input) {
			System.out.print(i);
		}
		
		br.close();
		
	}
}
