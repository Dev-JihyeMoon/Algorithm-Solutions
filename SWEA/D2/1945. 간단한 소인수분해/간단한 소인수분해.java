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
			
			int[] answer = primeFactorization(n);
			
			bw.write("#"+i+" ");
			for(int j:answer) {
				bw.write(j+" ");
			}
			bw.write("\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int[] primeFactorization(int n) {
		int[] key = {2, 3, 5, 7, 11};
		int[] answer = new int[key.length];
		int count = 0; 
		
		while(true) {
			if(n%key[count] == 0) {
				n /= key[count];
				answer[count]++;
				count = 0;
			} else {
				count++;
			}
			
			if(n == 1) {
				break;
			}
		}
		
		return answer;
	}
}