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
			
			int[] a = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			int[] b = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			int answer;
			
			if(size[0] >= size[1]) {
				answer = add(a, b);
			} else {
				answer = add(b, a);
			}
			
			bw.write("#"+i+" "+answer+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int add(int[] a, int[] b) {
		int answer = 0;
		int move = a.length - b.length;
		
		for(int i=0; i<=move; i++) {
			int temp = 0;
			
			for(int j=0; j<b.length; j++) {
				temp += a[j+i] * b[j];
			}
			if(temp > answer) {
				answer = temp;
			}
		}
		
		return answer;
		
	}
}
