import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringBuilder sb = new StringBuilder();
		
		int n = Integer.parseInt(br.readLine());
		
		int[] answer = new int[n];
		
		for(int i=0; i<n; i++) {
			answer[i] = Integer.parseInt(br.readLine());
		}
		
		Stack<Integer> temp = new Stack<>();
		Stack<Integer> output = new Stack<>();
		int point = 0;
		
		for(int i=1; i<=n; i++) {
			temp.add(i);
			sb.append("+\n");
			
			while(true) {
				if(point >= n || temp.isEmpty()) {
					break;
				}
				
				if(answer[point] == temp.peek()) {
					output.add(temp.pop());
					point++;
					sb.append("-\n");
				} else {
					break;
				}
			}
		}
	
		while(!temp.isEmpty()) {
			output.add(temp.pop());
			sb.append("-\n");
		}
		
		boolean check = true;
		for(int i=n-1; i>=0; i--) {
			
			if(answer[i] != output.pop()) {
				check = false;
				break;
			}
		}
		
		if(check) {
			System.out.print(sb);			
		} else {
			System.out.print("NO");
		}
		
		br.close();
		
	}
}
