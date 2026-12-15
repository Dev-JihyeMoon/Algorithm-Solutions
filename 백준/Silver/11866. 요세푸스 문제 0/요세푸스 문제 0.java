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
		
		Deque<Integer> queue = new ArrayDeque<>();
		Deque<Integer> output = new ArrayDeque<>();
		
		String[] input = br.readLine().split(" ");
		
		int N = Integer.parseInt(input[0]);
		int K = Integer.parseInt(input[1]);
		int count=1;
		
		for(int i=1; i<=N; i++) {
			queue.offer(i);
		}

		bw.write("<");
		while(true) {
			if(count != K) {
				queue.offer(queue.poll());
			} else {
				count -= K;
				bw.write(String.valueOf(queue.poll()));
				
				if(queue.size() != 0) {
					bw.write(", ");
				}
			}
			count++;

			if(queue.isEmpty())
				break;
		}
		bw.write(">");
		
		bw.flush();
		bw.close();
		br.close();
	}
}