import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		String[] nk = br.readLine().split(" ");
		int n = Integer.parseInt(nk[0]);
		int k = Integer.parseInt(nk[1]);
		
		int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		for(int i=1; i<n; i++) {
			for(int j=0; j<n-i; j++) {
				if(input[j]>input[j+1]) {
					int swap = input[j];
					input[j] = input[j+1];
					input[j+1] = swap;
				}
			}
		}
		
		System.out.print(input[n-k]);
		br.close();
		
	}
}
