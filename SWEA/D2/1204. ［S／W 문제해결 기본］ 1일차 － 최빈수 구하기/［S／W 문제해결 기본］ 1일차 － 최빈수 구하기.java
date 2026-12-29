import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		int t = Integer.parseInt(br.readLine());
	
		for(int i=0; i<t; i++) {
			int n = Integer.parseInt(br.readLine());
			int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			int answer = count(input);
			
			bw.write("#"+n+" "+answer+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int count(int[] n) {
		List<Integer> list = new ArrayList<>();
		list = Arrays.stream(n).boxed().collect(Collectors.toList());
		
		int[] check = new int[101];
		int max = 0;
		int maxNumber = 0;
		
		for(int i:list) {
			check[i]++;
			
			if(max < check[i]) {
				max = check[i];
				maxNumber = i;
			} else if(max == check[i]) {
				maxNumber = i>maxNumber?i:maxNumber;
			}
		}
		
		return maxNumber;
		
	}
}
