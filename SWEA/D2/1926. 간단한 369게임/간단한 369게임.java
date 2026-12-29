import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		
		int n = Integer.parseInt(br.readLine());
		
		game(n);
	}
	
	public static void game(int n) {
		
		String key = "369";
		
		for(int i=1; i<=n; i++) {
			String now = String.valueOf(i);
			boolean check = false;
			
			for(int j=0; j<now.length();j++) {
				String temp = String.valueOf(now.charAt(j));
				
				if(key.contains(temp)) {
					System.out.print("-");
					check = true;
				}
			}
			
			if(!check) {
				System.out.print(now);
			}
			
			
			System.out.print(" ");
		}
	}
	
}
