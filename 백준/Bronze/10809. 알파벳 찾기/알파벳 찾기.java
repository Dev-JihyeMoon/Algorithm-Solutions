
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String input = br.readLine();
		int[] output = new int[26];
		
		for(int i=0;i<26;i++) {
			output[i] = -1;
		}
		
		for(int i=0;i<input.length();i++) {
			int alphabet = input.charAt(i)-97;
			if(output[alphabet] == -1)
				output[alphabet] = i; 
		}
		
		for(int i=0;i<26;i++) {
			System.out.print(output[i]+" ");
		}
		br.close();
	}
}
