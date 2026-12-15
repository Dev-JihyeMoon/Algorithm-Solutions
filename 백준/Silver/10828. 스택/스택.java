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
		
		Stack<Integer> stack = new Stack<>();
		
		int n = Integer.parseInt(br.readLine());
		
		for(int i=0; i<n; i++) {
			String[] command = br.readLine().split(" ");
			
			switch(command[0]) {
			case "push":
				int x = Integer.parseInt(command[1]);
				stack.add(x);
				break;
			case "pop":
				if(stack.isEmpty()) {
					bw.write("-1");
				} else {
					bw.write(String.valueOf(stack.pop()));
				}
				bw.write("\n");
				break;
			case "size":
				bw.write(String.valueOf(stack.size()));
				bw.write("\n");
				break;
			case "empty":
				if(stack.isEmpty()) {
					bw.write("1");
				} else {
					bw.write("0");
				}
				bw.write("\n");
				break;
			case "top":
				if(stack.isEmpty()) {
					bw.write("-1");
				} else {
					bw.write(String.valueOf(stack.peek()));
				}
				bw.write("\n");
				break;
			}
		}
		
		bw.flush();
		bw.close();
		br.close();
	
	}
}
