import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		long input[] = Arrays.stream(br.readLine().split(" ")).mapToLong(Long::parseLong).toArray();

		long a = input[0], b = input[1];
		long sumA = a, sumB = b;
		long output;
		
		while(true) {
			if(sumA==sumB) {
				output = sumA;
				break;
			} else {
				if(sumA < sumB) {
					sumA += a;
				} else {
					sumB += b;
				}
			}
			
		}
		
		System.out.print(output);
		br.close();
		
		
	}
}