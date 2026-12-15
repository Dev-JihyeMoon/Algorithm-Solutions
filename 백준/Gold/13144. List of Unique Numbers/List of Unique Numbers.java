import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
	public static void main(String args[]) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int N = Integer.parseInt(br.readLine());
		int[] arr = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		boolean[] isVisited = new boolean[100001];
		int start=0, end=0, len=arr.length-1;
		long answer=0;
		while(start != len+1) {
			if(!isVisited[arr[end]] && end < len) {
				isVisited[arr[end]] = true;
				end++;
			} else if(isVisited[arr[end]]){
				answer += end-start;
				isVisited[arr[start]] = false;
				start++;
			} else {
				answer += end-start+1;
				start++;
			}
		}
		
		System.out.print(String.valueOf(answer));
		br.close();
	}
}
