import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		int t = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=t; i++) {
			
			int[][] input = new int[9][9]; 
			for(int j=0; j<9; j++) {
				input[j] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			}			
			
			int answer = sudoku(input);
			bw.write("#"+i+" "+answer+"\n");
 		}
		
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static int sudoku(int[][] input) {
		int answer;
		
		if(lengthCheck(input)==1 && widthCheck(input)==1 && boxCheck(input)==1) {
			answer = 1;
		} else {
			answer = 0;
		}
		
		return answer;
	}
	
	public static int lengthCheck(int[][] input) {
		int answer=1;
		
		for(int i=0; i<9; i++) {
			Set<Integer> set = new HashSet<>();
			
			for(int j=0; j<9; j++) {
				set.add(input[i][j]);
			}
			
			if(set.size() != 9) {
				answer = 0;
				break;
			}
			
		}
		
		return answer;
	}
	
	public static int widthCheck(int[][] input) {
		int answer=1;
		
		for(int i=0; i<9; i++) {
			Set<Integer> set = new HashSet<>();
			
			for(int j=0; j<9; j++) {
				set.add(input[j][i]);
			}
			
			if(set.size() != 9) {
				answer = 0;
				break;
			}
			
		}
		
		return answer;
	}
	
	public static int boxCheck(int[][] input) {
		int answer = 1;
		
		for(int i=0; i<9; i+=3) {
			for(int j=0; j<9; j+=3) {
				Set<Integer> set = new HashSet<>();
				
				for(int k=i; k<i+3; k++) {
					for(int l=j; l<j+3; l++) { 	 
						set.add(input[k][l]);
					}
				}
				if(set.size() != 9) {
					answer = 0;
					break;
				}
			}
		}
		
		return answer;
	}
}

