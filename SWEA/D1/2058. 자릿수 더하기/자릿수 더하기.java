import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		String n = br.readLine();
		int sum = 0;
		for(int i=0; i<n.length(); i++) {
			sum += Integer.parseInt(Character.toString(n.charAt(i)));
		}
		
		System.out.print(sum);
		
		br.close();
	}
}
