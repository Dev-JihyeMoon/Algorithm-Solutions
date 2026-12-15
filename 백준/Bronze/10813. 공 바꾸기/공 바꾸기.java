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
		
		String initial[] = bf.readLine().split(" ");
		
		int n = Integer.parseInt(initial[0]); //바구니, 공 번호 수
		int x = Integer.parseInt(initial[1]); //바구니에 공을 바꿀 힛수	
		
		int[] basket = new int[n];
		
		for(int i=0; i<n; i++) {
			basket[i] = i+1;
		}
		
		for(int i=0; i<x; i++) {
			String[] ball = bf.readLine().split(" ");
			
			int swap1 = Integer.parseInt(ball[0])-1;
			int swap2 = Integer.parseInt(ball[1])-1;  
			
			int temp = basket[swap1];
			
			basket[swap1] = basket[swap2];
			basket[swap2] = temp;
					
			
		}
		
		for(int i:basket) {
			bw.write(i+" ");
		}
		
		bw.close();
	}
}