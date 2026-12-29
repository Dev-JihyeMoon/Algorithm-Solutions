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
			int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			int answer = dateCalculation(input);
			
			bw.write("#"+i+" "+answer+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int dateCalculation(int[] input) {
		int[] day = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
		int answer = 0;
		
		if(input[0] == input[2]) {
			answer = input[3] - input[1] + 1;
		} else {
			answer = ( day[input[0]-1] - input[1] + 1 ) + input[3];
			
			for(int i=input[0]+1; i<input[2]; i++) {
				answer += day[i-1];
			}
		}
		
		return answer;
	}
}