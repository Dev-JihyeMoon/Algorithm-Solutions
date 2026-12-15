import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int max = 0;
		int[] point =  new int[2];
		
		for(int i=0; i<9; i++) {
			String[] input = br.readLine().split(" ");
			
			for(int j=0; j<9; j++) {
				if(max <= Integer.parseInt(input[j])) {
					max = Integer.parseInt(input[j]);
					point[0] = i+1;
					point[1] = j+1;
				}
			}
		}
		
		System.out.print(max+"\n"+point[0]+" "+point[1]);
		
		br.close();
	}
}