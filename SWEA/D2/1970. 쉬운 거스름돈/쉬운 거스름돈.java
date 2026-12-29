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
		int[] check = {50000, 10000, 5000, 1000, 500, 100, 50, 10};
		
		for(int i=1; i<=t; i++) {
			int n = Integer.parseInt(br.readLine());
			int[] output = new int[8];
			
			for(int j=0; j<check.length; j++){
				if(n>=check[j]) {
					output[j] = n/check[j];
					n -= check[j]*output[j];
				}
			}
			
			bw.write("#"+i+"\n");
			for(int j:output) {
				bw.write(j+" ");
			}
			bw.write("\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
}