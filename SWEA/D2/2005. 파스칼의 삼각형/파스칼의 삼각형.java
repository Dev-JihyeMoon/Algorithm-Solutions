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
		
		for(int run=1; run<=t; run++) {
			bw.write("#"+run+"\n");
			
			int n = Integer.parseInt(br.readLine());
			int[][] output = new int[n][n];
			
			for(int i=0; i<n; i++) {
				if(i==0) {
					output[0][0] = 1;
					bw.write("1\n");
					continue;
				}
				
				for(int j=0; j<i+1; j++) {
					if(j==0 || j==i) {
						output[i][j] = 1;
						bw.write(output[i][j]+" ");
						continue;
					}
					
					output[i][j] = output[i-1][j-1] + output[i-1][j];
					bw.write(output[i][j]+" ");
				}
				bw.write("\n");
				
			}
		}
		
		
		
		bw.flush();
		bw.close();
		br.close();
	}
	
}