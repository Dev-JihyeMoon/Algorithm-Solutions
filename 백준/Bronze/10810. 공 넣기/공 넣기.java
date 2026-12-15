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
		int x = Integer.parseInt(initial[1]); //바구니에 공을 담을 횟수		
		
		int[] basket = new int[n];
		
		for(int i=0; i<x; i++) {
			String[] ball = bf.readLine().split(" ");
			
			int first = Integer.parseInt(ball[0])-1; // 배열에서 첫 인덱스는 0이기 때문에 -1을 해줌
			int finish = Integer.parseInt(ball[1]);  // 끝 인덱스는 포함되지 않기 때문에 배열 인덱스보다 1이 더 많아야 함. 따라서 -1을 안함.
			int ballNumber = Integer.parseInt(ball[2]);
			
			Arrays.fill(basket, first, finish, ballNumber);
		}
		
		for(int i:basket) {
			bw.write(i+" ");
		}
		
		bw.close();
	}
}