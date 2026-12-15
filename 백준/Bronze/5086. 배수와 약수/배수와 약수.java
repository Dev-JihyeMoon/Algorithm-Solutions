import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		while(true) {
			String[] input = br.readLine().split(" ");
			
			int i = Integer.parseInt(input[0]);
			int j = Integer.parseInt(input[1]);
			
			if(i>j && i%j == 0) {
				bw.write("multiple\n");
			} else if(i<j && j%i == 0){
				bw.write("factor\n");
			} else if(i == 0 && j ==0) {
				break;
			} else {
				bw.write("neither\n");
			}
				
		}
		
		bw.flush();
		bw.close();
		br.close();
	
	}
}
