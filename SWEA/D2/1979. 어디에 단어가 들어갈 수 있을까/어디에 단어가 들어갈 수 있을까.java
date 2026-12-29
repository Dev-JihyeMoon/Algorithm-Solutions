import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		int t = Integer.parseInt(br.readLine());
		int answer = 0;
		
		for(int i=1; i<=t; i++) {
			//n과 k입력
			int[] nk = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			int n = nk[0];
			int k = nk[1];
			
			//퍼즐 입력
			int[][] box = new int[n][n];
			for(int j=0; j<n; j++) {
				box[j] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			}

			//단어가 들어가는 공간 수 탐색
			answer = searchLength(k, box);
			
			//출력
			bw.write("#"+i+" "+answer+"\n");
			
		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int searchLength(int k, int[][] box) {
		int answer = 0;
		int boxCount = 0; 
		
		for(int i=0; i<box.length; i++) {
			// 가로 탐색
			boxCount = 0; 
			for(int j=0; j<box[i].length; j++) {
				if(box[i][j] == 1) {
					boxCount++;
				} else if(boxCount == k) {
					answer++;
					boxCount = 0;
					continue;
				} else {
					boxCount = 0;
					continue;
				}
				
				if(j==box[i].length-1 && boxCount==k) {
					answer++;
				}
			}
			
			//세로 탐색
			boxCount = 0; 
			for(int j=0; j<box.length; j++) {
				if(box[j][i] == 1) {
					boxCount++;
				} else if(boxCount == k) {
					answer++;
					boxCount = 0;
					continue;
				} else {
					boxCount = 0;
					continue;
				}
				
				if(j==box.length-1 && boxCount==k) {
					answer++;
				}
			}
		}
		
		return answer;
	}
}