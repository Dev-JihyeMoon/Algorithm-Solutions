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
				
		String[] initial = bf.readLine().split(" ");
		
		int basketNumber = Integer.parseInt(initial[0]), mix = Integer.parseInt(initial[1]);
		int[] basket = new int[basketNumber];
		int[][] array = new int[mix][2];
		
		for(int i=0; i<basketNumber; i++) {
			basket[i] = i+1;
		}
		
		for(int i=0; i<mix; i++) {
			String[] input = bf.readLine().split(" ");
			array[i][0] = Integer.parseInt(input[0]);
			array[i][1] = Integer.parseInt(input[1]);
		}
		
		for(int i=0; i<mix; i++) {
			int[] copy = new int[basket.length];
			System.arraycopy(basket, 0, copy, 0, basket.length);
			
			int first = array[i][0]-1;
			
			for(int j=array[i][1]-1; j>=array[i][0]-1; j--) {
				basket[j] = copy[first];
				first++;
			}
		}
		
		for(int i:basket) {
			bw.write(i+" ");
		}
		bw.close();
	}
}