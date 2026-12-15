import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		
		System.out.print(fibonacci(n));
        
        br.close();
		
	}
	
	public static int fibonacci(int n) {
		if(n <= 1) {
			return n;
		} else {
			return fibonacci(n-1)+fibonacci(n-2);
		}
	}
	
}