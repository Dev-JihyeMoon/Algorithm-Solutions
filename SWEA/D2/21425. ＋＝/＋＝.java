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
			
			int x = input[0]>input[1]?input[0]:input[1];
			int y = input[0]>input[1]?input[1]:input[0];
			int n = input[2];
			
			int sum = y, answer = 0;
						
			while(true) {
				y += x;
				answer++;
				
				if(y>n) {
					break;
				}
				
				int temp = x;
				x = y; 
				y = temp;
		}
		
		bw.write(answer+"\n");	
	}
		
		bw.flush();
		bw.close();
		br.close();
	}
}
