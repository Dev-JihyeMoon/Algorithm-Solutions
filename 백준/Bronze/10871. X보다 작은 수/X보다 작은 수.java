import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		
		//n, x input
		int n, x;
		
		String input[] = bf.readLine().split(" ");
		
		n = Integer.parseInt(input[0]); //배열 수 
		x = Integer.parseInt(input[1]); //기준 값
		
		String a[] = bf.readLine().split(" "); // 수열 A
		
		
		for(int i=0; i<n; i++) {
			if(Integer.parseInt(a[i]) < x) {
				System.out.print(a[i]+" ");
			}
		}
	}
}