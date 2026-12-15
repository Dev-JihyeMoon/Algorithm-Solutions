import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int count = Integer.parseInt(br.readLine());
		String[] output = new String[count];
		
		for(int i = 0; i<count; i++) {
			String[] input = br.readLine().split(" ");
			String temp ="";

			for(int j=0; j<input[1].length(); j++) {
				for(int k=0; k<Integer.parseInt(input[0]); k++) {
					temp += input[1].charAt(j);
				}
			}
			output[i] = temp;
		}
		
		for(int i=0; i<count; i++) {
			System.out.print(output[i]+"\n");
		}
	}
}