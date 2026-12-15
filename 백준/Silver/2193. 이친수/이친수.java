import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	static long[] fibo = new long[91];
	static int N;
	
	public static void main(String args[]) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		N = Integer.parseInt(br.readLine());
		fibo[0] = fibo[1] = 1;
		
		dp(1);
		
		System.out.print(String.valueOf(fibo[N-1]));
		br.close();
		
	}
	
	public static void dp(int point) {
		if(point == N) {
			return;
		}
		
		fibo[point+1] = (fibo[point]+fibo[point-1]);
		dp(++point);
	}
}