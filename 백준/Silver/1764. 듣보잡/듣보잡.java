import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st = new StringTokenizer(br.readLine());
				
		int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());
		HashSet<String> list = new HashSet<>();
		List<String> answer = new ArrayList<String>();

		for(int i=0; i<n; i++) {
			list.add(br.readLine());
		}
		
		for(int i=0; i<m; i++) {
			String input = br.readLine();
			
			if(list.contains(input)) {
				answer.add(input);
			}
		}
		br.close();
		
		Collections.sort(answer);
		
		bw.write(answer.size()+"\n");
		for(String i:answer) {
			bw.write(i+"\n");
		}
		
		bw.flush();
		bw.close();
	}
	
}