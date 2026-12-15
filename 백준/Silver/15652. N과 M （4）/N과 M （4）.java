import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
	static int n, m;
	static int[] arr = new int[9];
	//static boolean[] isused = new boolean[9];
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		n = input[0];
		m = input[1];
	
		func(0, 1);
		
		br.close();
		bw.flush();
		bw.close();
	}
	
	public static void func(int k, int temp) throws IOException {
		if(k==m) {
			for(int i=0; i<m; i++) {
				bw.write(arr[i]+" ");
			}
			bw.write("\n");
			return;
		}
		
		for(int i=temp; i<=n; i++) {
			//if(!isused[i]) {
				arr[k] = i;
				func(k+1, i);
			//}
		}
		
		//isused[arr[0]] = true;
	}
}