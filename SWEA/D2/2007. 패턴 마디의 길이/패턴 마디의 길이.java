import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		int n = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=n; i++) {
			String t = br.readLine();
			
			System.out.println("#"+i+" "+pattern(t));
		}
		
	}
	
	public static int pattern(String t) {
		
		String temp = "";
		
		for(int i=1; i<t.length(); i++) {			
			temp = t.substring(0, i);
			boolean check = true;
			
			for(int j=0; j<t.length()-10; j+=i) {
				String now = t.substring(j, j+i);
				
				if(!temp.equals(now)) {
					check = false;
					break;
				}
			}
			
			if(check) {
				break;
			}
		}
		
		return temp.length();
	}
}