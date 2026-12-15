import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		int n = input[0], size = input[1];
		
		int[] boy = new int[6];
		int[] girl = new int[6];
		
		for(int i=0; i<n; i++) {
			int[] now = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			if(now[0]==1) {
				boy[now[1]-1]++;
			} else {
				girl[now[1]-1]++;
			}
		}
		
		int answer = 0;
		
		for(int i=0; i<6; i++) {
			answer += boy[i]/size;
			boy[i] %= size;
			
			if(boy[i] != 0) {
				answer++;
			}
			
			answer += girl[i]/size;
			girl[i] %= size;
			
			if(girl[i] != 0) {
				answer++;
			}
			
		}
		
		System.out.print(answer);
		br.close();
	}
	
}
