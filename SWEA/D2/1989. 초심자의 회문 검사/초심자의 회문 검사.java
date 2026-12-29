import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		int t = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=t; i++) {
			String n = br.readLine();
			bw.write("#"+i+" "+palindrome(n)+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int palindrome(String n) {		
		for(int i=0; i<n.length()/2; i++) {
			char start = n.charAt(i);
			char end = n.charAt(n.length()-1-i);
			
			if(start != end) {
				return 0;
			}
		}
		
		return 1;
	}

}