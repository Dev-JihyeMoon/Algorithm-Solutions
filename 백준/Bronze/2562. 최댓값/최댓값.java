import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int array[] = new int[9];
		int max=array[0], number=0;
		
		for(int i=0; i<9; i++) {
			array[i] = Integer.parseInt(bf.readLine());
			
			if(max < array[i]) {
				max = array[i];
				number = i;
			}
		}
		
		bw.write(max+"\n"+(number+1));
		bw.close();
	}
}