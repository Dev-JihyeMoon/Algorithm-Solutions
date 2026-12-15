import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		int n = Integer.parseInt(br.readLine());
		int[] num = new int[n], supervisor = new int[2];
		num = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		supervisor = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		long answer = n;
		

		for(int i=0; i<n; i++) {
			num[i] -= supervisor[0];
			if(num[i]<=0) {
				continue;
			}
			
			answer += num[i]/supervisor[1];
			
			if(num[i]%supervisor[1] != 0) {
				answer++;
			} 
		}
		
		System.out.print(answer);
		br.close();
	}
}