import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader (System.in));

		int num = Integer.parseInt(br.readLine());
		String[] output = new String[num];
		
		for(int i=0; i<num; i++) {
			StringBuilder sb = new StringBuilder();
			String input = br.readLine();
			int size = input.length();
			
			sb.append(input.charAt(0));
			sb.append(input.charAt(size-1));
			
			output[i] = sb.toString();
			
			sb.delete(0, sb.length());
		}
		
		for(int i=0; i<num; i++) {
			System.out.print(output[i]+"\n");
		}
		
	}
}