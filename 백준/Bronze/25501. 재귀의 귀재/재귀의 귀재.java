import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.parseInt(br.readLine());
		
		for(int i=0; i<n; i++) {
			String input = br.readLine();
			count = 0;
			bw.append(isPalidrome(input)+" "+count+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	static int count;
	
	public static int isPalidrome(String s) {
		return recursion(s, 0, s.length()-1);
	}
	
	public static int recursion(String s, int l, int r) {
		count++;
		
		if(l >= r) {
			return 1;
		} else if(s.charAt(l) != s.charAt(r)) {
			return 0;
		} else {
			return recursion(s, l+1, r-1);
		}
	}
}
