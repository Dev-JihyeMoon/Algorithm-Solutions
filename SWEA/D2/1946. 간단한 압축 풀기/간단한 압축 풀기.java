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

			String[][] input = new String[n][2];
			for(int j=0; j<n; j++) {
				input[j] = br.readLine().split(" ");
			}
			
			bw.write("#"+i+"\n");
			int count = 0;
			for(int j=0; j<n; j++) {
				int temp = Integer.parseInt(input[j][1]);
				for(int k=0; k<temp; k++) {
					count++;
					bw.write(input[j][0]);
					
					if(count==10) {
						bw.write("\n");
						count = 0;
					}
				}
			}
			
            bw.write("\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
		
	}
}