import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(bf.readLine());
		String number = bf.readLine();
		String array[] = number.split(" ");
		int v = Integer.parseInt(bf.readLine());
		
		int count = 0;
		
		for(int i=0; i<n; i++) {
			if(Integer.parseInt(array[i]) == v) {
				count++;
			}			
		}
		
		System.out.print(count);
		
	}
}