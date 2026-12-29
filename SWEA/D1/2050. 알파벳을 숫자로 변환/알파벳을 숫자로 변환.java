import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] arge) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String input = br.readLine();
		
		for(int i=0; i<input.length(); i++) {
			int output = input.charAt(i) - 64;
			System.out.print(output+" ");
		}
	}
}
