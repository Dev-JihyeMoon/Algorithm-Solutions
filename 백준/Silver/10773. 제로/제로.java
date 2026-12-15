import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int K = Integer.parseInt(br.readLine()), sum = 0;
		Deque<Integer> stack = new ArrayDeque<>();
		
		for(int i=0; i<K; i++) {
			int input = Integer.parseInt(br.readLine());
			
			if(input == 0) {
				if(stack.size() != 0)
					stack.pop();
			} else {
				stack.push(input);
			}
		}
		
		if(stack.isEmpty()) {
			System.out.print(sum);
		} else {
			while(!stack.isEmpty()) {
				sum+=stack.pop();
			}
			
			System.out.print(sum);
		}
		
		br.close();
		
	}
}