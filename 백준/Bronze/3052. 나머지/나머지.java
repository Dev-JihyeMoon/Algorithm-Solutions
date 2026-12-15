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
				
		int[] array = new int[10];
		int count=0;
		
		for(int i=0; i<10; i++) {
			int number = Integer.parseInt(bf.readLine());
			array[i] = number%42;
		}
		
		for(int i=0; i<10; i++) {
			if(array[i] != -1) {
				for(int j=i+1; j<10; j++) {
					if(array[i] == array[j]) {
						array[j] = -1;
					}
				}
				count++;
			}
		}
		
		bw.write(count+"\n");
		bw.close();
	}
}