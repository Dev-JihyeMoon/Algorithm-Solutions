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
			int[] answer = add(input);
			
			bw.write("#"+i+" "+answer[0]+" "+answer[1]+"\n");
 		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int[] add(int[] input) {
		int[] x = Arrays.copyOfRange(input, 0, 2);
		int[] y = Arrays.copyOfRange(input, 2, 4);
		
		int[] answer = new int[2];
		
		if(x[1]+y[1] >= 60) {
			answer[1] = (x[1]+y[1]) - 60;
			answer[0]++;
		} else {
			answer[1] = x[1]+y[1];
		}
		
		if(x[0]+y[0]+answer[0] >=13) {
			answer[0] += x[0]+y[0] - 12;
		} else {
			answer[0] += x[0]+y[0];
		}
		
		return answer;
		
	}
}
