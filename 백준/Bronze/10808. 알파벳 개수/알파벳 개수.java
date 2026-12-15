import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		String str = br.readLine();
		int[] alp = new int[26];
		for(int i=0; i<str.length(); i++) {
			char now = str.charAt(i);
			
			alp[now-97]++;
		}
		
		for(int i:alp) {
			bw.write(i+" ");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
}
