import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

class Solution {
	public static void main(String args[]) throws Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int T = Integer.parseInt(br.readLine());
		String[] output = new String[T];
		for(int i=0; i<T; i++) {
			int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			if(input[0] >  input[1])
				output[i] = ">";
			else if(input[0] < input[1])
				output[i] = "<";
			else
				output[i] = "=";
			
		}
		
		for(int i=1; i<=T; i++) {
			System.out.println("#"+i+" "+output[i-1]);
		}
	}
}