import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		int t = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=t; i++) {
			int n = Integer.parseInt(br.readLine());
			int input[] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			Long answer = project(n, input);
			bw.write("#"+i+" "+answer+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static Long project(int n, int[] input) {
		Long sum = 0L;
		int top = input[n-1];
		
		
		for(int i=n-2; i>=0; i--) {
			if(top<input[i]) {
				top = input[i];
				continue;
			} 
			sum += top - input[i];
		}
		
		return sum;
	}
	
}