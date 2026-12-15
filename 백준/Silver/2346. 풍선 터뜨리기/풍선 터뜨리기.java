import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		Deque<int[]> deque = new ArrayDeque<>();
		
		int N = Integer.parseInt(br.readLine());
		
		String[] input = br.readLine().split(" ");
		
		for(int i=0; i<N; i++) {
			int[] j = {i+1, Integer.parseInt(input[i])};
			deque.offer(j);
		}
		
		
		while(true) {
			int[] now = deque.poll();
			
			if(deque.isEmpty()) {
				bw.write(String.valueOf(now[0]));
				break;
			} else {
				bw.write(String.valueOf(now[0])+" ");
			}
			
			if(now[1]>0) {
				for(int i=1; i<now[1]; i++) {
					deque.offerLast(deque.poll());
//					System.out.println(deque);
				}
			} else {
				for(int i=0; i<Math.abs(now[1]); i++) {
					deque.offerFirst(deque.pollLast());
//					System.out.println(deque);
				}
			}
			
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
}