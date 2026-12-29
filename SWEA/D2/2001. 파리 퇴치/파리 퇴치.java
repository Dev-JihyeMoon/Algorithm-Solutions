import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int t = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=t; i++) {			
			int[] size = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			int[][] N = new int[size[0]][size[0]];
			int M = size[1];
			
			for(int j=0; j<size[0]; j++) {
				N[j] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			}
			
			bw.write("#"+i+" "+kill(N, M)+"\n");
			
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int kill(int[][] n, int m) {
		
		int max = 0;
		int[][] temp = new int[m][m];
		
		for(int i=0; i<n.length-m+1; i++) {
			for(int j=0; j<n.length-m+1; j++) {
				for(int k=0; k<m; k++) {
					temp[k] = Arrays.copyOfRange(n[i+k], j, j+m);					
				}
				
				if(max < sum(temp)) {
					max = sum(temp);
				}
			}
		}
		
		return max;
		
	}
	
	public static int sum(int[][] m) {
		int temp = 0;
		
		for(int i=0; i<m.length; i++ ) {
			for(int j=0; j<m.length; j++) {
				temp += m[i][j];
			}
		}
		
		return temp;
	}
	
}