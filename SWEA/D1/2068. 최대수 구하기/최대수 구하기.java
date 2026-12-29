import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Solution {
	public static void main(String[] arge) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int t = Integer.parseInt(br.readLine());

		for(int i=0; i<t; i++) {
			int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			int max = 0;
			
			for(int j=0; j<10; j++) {
				if(max < input[j])
					max = input [j];
			}
			
			bw.write("#"+(i+1)+" "+max+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
		
	}
}
