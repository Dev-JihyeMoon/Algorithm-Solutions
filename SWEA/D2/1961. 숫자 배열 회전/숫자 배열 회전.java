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

		for(int i=1; i<=t; i++) {
			int n = Integer.parseInt(br.readLine());
			int[][] box = new int[n][n];
			String[][] answer = new String[n][3];
			
			for(int j=0; j<n; j++) {
				box[j] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			}
			answer = rotation(n, box);
			
			bw.write("#"+i+"\n");
			for(String[] j:answer) {
				for(String k:j) {
					bw.write(k+" ");
				}
				bw.write("\n");
			}
		}
		
		bw.flush();
		bw.close();
		br.close();
		
	}
	
	public static String[][] rotation(int n, int[][] box){
		String[][] answer = new String[n][3];
		String[] temp = new String[n];
		
		
		temp = rotation90(box);
		for(int i=0; i<n; i++) {
			answer[i][0] = temp[i];
		}
		
		temp = rotation180(box);
		for(int i=0; i<n; i++) {
			answer[i][1] = temp[i];
		}
		
		temp = rotation270(box);
		for(int i=0; i<n; i++) {
			answer[i][2] = temp[i];
		}
		
		return answer;
	}
	
	public static String[] rotation90(int[][] box) {
		String[] answer = new String[box.length];
		
		for(int i=0; i<box.length; i++) {
			String temp = "";
			for(int j=box.length-1; j>=0; j--) {
				temp += Integer.toString(box[j][i]);
			}
			answer[i] = temp;
		}
		
		return answer;
	}
	
	public static String[] rotation180(int[][] box) {
		String[] answer = new String[box.length];
		int point = 0;
		
		for(int i=box.length-1; i>=0; i--) {
			String temp = "";
			for(int j=box.length-1; j>=0; j--) {
				temp += Integer.toString(box[i][j]);
			}
			answer[point] = temp;
			point++;
		}
		
		return answer;
	}
	
	public static String[] rotation270(int[][] box) {
		String[] answer = new String[box.length];
		int point = 0;
		
		for(int i=box.length-1; i>=0; i--) {
			String temp = "";
			for(int j=0; j<=box.length-1; j++) {
				temp += Integer.toString(box[j][i]);
			}
			answer[point] = temp;
			point++;
		}
		
		return answer;
	}
	
}