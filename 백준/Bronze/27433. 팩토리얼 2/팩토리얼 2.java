import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		System.out.print(factorial(n));
        br.close();
		
	}
	
	public static long factorial(int i) {
		if(i == 0) {
			return 1;
		} else {
			return i*factorial(i-1);
		}
	}
}
