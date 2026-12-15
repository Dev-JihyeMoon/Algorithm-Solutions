import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException{
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int t = Integer.parseInt(bf.readLine());
		int[][] input = new int[t][2];
		int[] sum = new int[t];
		
		for(int i=0; i<t; i++) {
			String number = bf.readLine();
			String array[] = number.split(" ");
			
			input[i][0] = Integer.parseInt(array[0]);
			input[i][1] = Integer.parseInt(array[1]);
			
			
			sum[i] = input[i][0]+input[i][1];
		}
		
		for(int i=0; i<t; i++) {
			bw.write( "Case #"+(i+1)+": "+input[i][0]+" + "+input[i][1]+" = "+sum[i]+"\n" );
		}
		
		bw.close();
		
	}
}