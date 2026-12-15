
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		int output = 0;
		
		for(int i=1; i<n; i++) {
			String m = Integer.toString(i);
			int sum = i;
			
			for(int j=1; j<=m.length(); j++) {
				String now = Character.toString(m.charAt(j-1));
				sum += Integer.parseInt(now);
			}
			
			if(sum==n) {
				output=i;
				break;
			}
		}
		
		System.out.print(output);
		
	}
}