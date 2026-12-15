import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
	static int answer = 0, n, s;
	static int[] arr;

	public static void main(String[] args) throws IOException {		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		n = input[0];
		s = input[1];
		arr = new int[n];
		
		arr = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		func(0, 0);
		
		System.out.print(s==0?answer-1:answer);
		br.close();
		
	}
	
	public static void func(int count, int total) {
		if(count == n) {
			if(total == s) {
				answer++;
			}
			return;
		}
		
		func(count+1, total);
		func(count+1, total + arr[count]);
	}
}