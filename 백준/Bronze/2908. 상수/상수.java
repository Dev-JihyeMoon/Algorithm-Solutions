import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String[] input = br.readLine().split(" ");
		
		String[] reverse = {"", ""};
		
		for(int i = 2; i>=0; i--) {
			reverse[0]+=input[0].charAt(i);
			reverse[1]+=input[1].charAt(i);					
		}
		
		if(Integer.parseInt(reverse[0])>Integer.parseInt(reverse[1])) {
			System.out.print(reverse[0]);
		} else {
			System.out.print(reverse[1]);
		}
		br.close();
	}
}
