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
			int input = Integer.parseInt(br.readLine());
			
			if(input == -1) {
				break;
			} 
			
			int sum=0;
			
			for(int i=1; i<input; i++) {
				if(input%i==0) {
					sum+=i;
				}
			}
			
			if(sum == input) {
				bw.append(input+" = 1");
				for(int i=2; i<input; i++) {
					if(input%i==0) {
						bw.append(" + "+i);
					}
				}
				bw.append("\n");
			} else {
				bw.append(input+" is NOT perfect.\n");
			}
			
			
		}
		
		bw.flush();
		bw.close();
		br.close();
	
	}
}