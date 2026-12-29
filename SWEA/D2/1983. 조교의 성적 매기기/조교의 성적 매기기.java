import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		int t = Integer.parseInt(br.readLine());
		String[] credit = {"A+", "A0", "A-", "B+", "B0", "B-", "C+", "C0", "C-", "D0"};
		
		for(int i=1; i<=t; i++) {
			int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			int n = input[0], k = input[1];
			
			//점수 입력 받기
	        Map<Integer, Float> score = new HashMap<Integer, Float>();
			for(int j=1; j<=n; j++) {
				input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
				score.put(j, (float) (input[0] * 0.35 + input[1] * 0.45 + input[2] * 0.2));
			}
			
			//정렬 
			List<Integer> temp = new ArrayList<>(score.keySet());
			temp.sort((object1, object2) -> score.get(object2).compareTo(score.get(object1)));
			
			//학점 부여
			Map<Integer, String> studentCreait = new HashMap<Integer, String>();
			int count = 0, creditPoint=0;
			
			for(Integer key:temp) {
				studentCreait.put(key, credit[creditPoint]);
				count++;
				
				if(count == n/10) {
					count = 0;
					creditPoint++;
				}
			}
			
			//출력
			bw.write("#"+i+" "+studentCreait.get(k)+"\n");
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
}