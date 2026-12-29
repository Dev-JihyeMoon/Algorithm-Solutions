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
			int n = Integer.parseInt(br.readLine());
			int temp = 0;
			
			for(int j=1; j<=n; j++) {
				if(j%2!=0) {
					//홀수 일 경우
					temp+=j;
				} else {
					//짝수 일 경우
					temp-=j;
				}
			}
			
			bw.write("#"+i+" "+temp+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
}
