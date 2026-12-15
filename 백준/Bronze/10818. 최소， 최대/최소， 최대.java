import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
				
		int n = Integer.parseInt(bf.readLine());
		String input[] = bf.readLine().split(" ");
		int max = Integer.parseInt(input[0]), min = Integer.parseInt(input[0]);
		
		for(int i=0; i<n; i++) {
			int temp = Integer.parseInt(input[i]);
			
			if(temp > max) {
				max = temp;
			} else if (temp < min) {
				min = temp;				
			}
		}
		
		bw.write(min+" "+max);
		bw.close();
		
	}
}