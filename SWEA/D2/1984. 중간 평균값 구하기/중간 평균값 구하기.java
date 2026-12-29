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
			int[] temp = sortAndSlice(Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray());
			
			bw.write("#"+i+" "+average(temp)+"\n");
			
		}
		
		bw.flush();
		bw.close();
		br.close();
		
	}
	
	public static int[] sortAndSlice(int[] input) {
		for(int i=1; i<10; i++) {
			for(int j=0; j<10-i; j++) {
				if(input[j]>input[j+1]) {
					int temp = input[j];
					input[j] = input[j+1];
					input[j+1] = temp;
				}
			}
		}
		
		return Arrays.copyOfRange(input, 1, input.length-1);
	}
	
	public static String average(int[] input) {
		int sum = 0;
		
		for(int i=0; i<8; i++) {
			sum += input[i];
		}
		
		double output = (double)sum/8;
		
		return String.format("%.0f", output);
		
	}
	
}