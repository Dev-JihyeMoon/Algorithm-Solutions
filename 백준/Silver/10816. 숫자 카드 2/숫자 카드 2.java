import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.HashMap;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.parseInt(br.readLine());
		int[] nInput = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		int m = Integer.parseInt(br.readLine());
		int[] mInput = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

		HashMap<Integer, Integer> map = new HashMap<>();
		
		for(int i=0; i<m; i++) {
			map.put(mInput[i], 0);
		}
		
		for(int i=0; i<n; i++) {
			if(map.containsKey(nInput[i])) {
				map.put(nInput[i], map.get(nInput[i]) + 1);
			}
		}
		
		for(int i=0; i<m; i++) {
			bw.write(map.get(mInput[i])+" ");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
}