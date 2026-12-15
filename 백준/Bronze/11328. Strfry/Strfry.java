import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.parseInt(br.readLine());
		
		for(int i=0; i<n; i++) {
			String[] input = br.readLine().split(" ");
			
			int[] arr = new int[26];
			
			for(int j=0; j<input[0].length(); j++) {
				arr[input[0].charAt(j) - 'a']++;
			}
			
			for(int j=0; j<input[1].length(); j++) {
				arr[input[1].charAt(j) - 'a']--;
			}
			
			boolean check = true;
			
			for(int j=0; j<arr.length; j++) {
				if(arr[j]!=0) {
					check = false;
					break;
				}
			}
			
			if(check) {
				bw.write("Possible\n");
			} else {
				bw.write("Impossible\n");
			}
		}
		
		br.close();
		bw.flush();
		bw.close();
	}
}