import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		
		int N = Integer.parseInt(br.readLine());
		int temp;
		int[] A = new int[N];
		Deque<Integer> B = new ArrayDeque<>();
	
		String[] inputA = br.readLine().split(" ");
		String[] inputB = br.readLine().split(" ");
		
		for(int i=0; i<N;i++) {
			A[i] = Integer.parseInt(inputA[i]);
			if(A[i] == 0)
				B.offerLast(Integer.parseInt(inputB[i]));	
		}
		
		int M = Integer.parseInt(br.readLine());
		String[] inputM = br.readLine().split(" ");
		
		int i=0;
		while(i!=M) {
			temp = Integer.parseInt(inputM[i]);
			
			B.offerFirst(temp);
			sb.append(B.pollLast()).append(" ");
			i++;
			
		}
		System.out.print(sb);
		br.close();
	}
}
