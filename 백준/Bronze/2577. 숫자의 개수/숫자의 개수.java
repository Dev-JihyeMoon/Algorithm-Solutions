import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		int[] input = new int[3];
		int[] number = new int[10];
		
		for(int i=0; i<3; i++) {
			input[i] = Integer.parseInt(br.readLine());
		}
		String total =String.valueOf(input[0]*input[1]*input[2]);
		
		for(int i=0; i<total.length();i++) {
			number[total.charAt(i) - 48]++;
		}
		
		for(int i:number) {
			bw.write(i+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
		
	}
}