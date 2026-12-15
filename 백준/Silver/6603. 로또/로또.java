import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
	
	static int[] numbers, output;
	static boolean[] isused;
	static int n;
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
	public static void main(String[] args) throws IOException {		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		while(true) {
			int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			if(input[0] == 0) {
				break;
			}
			
			n = input[0];
			numbers = new int[n];
			isused = new boolean[n];
			output = new int[6];
			numbers = Arrays.copyOfRange(input, 1, input.length);
			
			func(0, 0);
			
			bw.write("\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static void func(int count, int depth) throws IOException {
		if(count == 6) {
			for(int i=0; i<6; i++) {
				bw.write(output[i]+" ");
			}
			bw.write("\n");
			return;
		}
		
		for(int i=depth; i<n; i++) {
				output[count] = numbers[i];
				func(count+1, i+1);
		}
	}
}