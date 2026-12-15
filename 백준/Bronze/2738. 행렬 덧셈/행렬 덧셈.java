import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		String[] size = br.readLine().split(" ");
	
		int n = Integer.parseInt(size[0]), m = Integer.parseInt(size[1]);
		int[][] sum = new int[n][m];
		
		for(int i=0; i<n; i++) {
			String[] input = br.readLine().split(" ");
			
			for(int j=0; j<m; j++) {
				sum[i][j] = Integer.parseInt(input[j]);
			}
		}
		
		for(int i=0; i<n; i++) {
			String[] input = br.readLine().split(" ");
			
			for(int j=0; j<m; j++) {
				bw.write(sum[i][j]+ Integer.parseInt(input[j])+" ");
			}
			if(i!=(m-1))
				bw.write("\n");	
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
}