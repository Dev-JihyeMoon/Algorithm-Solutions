import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		String input = br.readLine();
		String[] crotia = {"c=", "c-", "dz=", "d-", "lj", "nj", "s=", "z="};
		
		for(String i:crotia) {
			input = input.replaceAll(i, "@");
			
		}
		
		System.out.print(input.length());
	}
}
