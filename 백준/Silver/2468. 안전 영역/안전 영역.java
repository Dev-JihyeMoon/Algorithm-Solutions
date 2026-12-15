
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Queue;

public class Main {
	static int size;
	public static void main(String[] args) throws IOException {		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		size = Integer.parseInt(br.readLine());
		
		int[][] board = new int[size][size];
		LinkedHashSet<Integer> len = new LinkedHashSet<>();
		
		//높이 입력받기
		for(int i=0; i<size; i++) {
			board[i] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			
			for(int j:board[i]) {
				len.add(j);
			}
		}
		
		int max = 1;
		for(int i:len) {
			boolean[][] temp = flood(board, i);

			int safe = count(temp);
			if(max < safe) {
				max = safe;
				
			}
		}
		
		System.out.print(max);
		
		br.close();
	}
	
	public static boolean[][] flood(int[][] board, int len){
		boolean[][] output = new boolean[size][size];
		
		for(int i=0; i<size; i++) {
			for(int j=0; j<size; j++) {
				if(board[i][j] <= len) {
					output[i][j] = true;
				}
			}
		}
		
		return output;
	}
	
	public static int count(boolean[][] board) {
		int count = 0;
		for(int i=0; i<size; i++) {
			for(int j=0; j<size; j++) {
				if(!board[i][j]) {
					count++;
					board = bfs(board, i, j);
				}
			}
		}
		
		return count;
	}
	
	public static boolean[][] bfs(boolean[][] board, int startX, int startY){
		int[] dx = {1, 0, -1, 0}, dy = {0, 1, 0, -1};
		Queue<int[]> queue = new LinkedList<>();

		int[] start = {startX, startY};
		board[startX][startY] = true;
		queue.add(start);
		
		while(!queue.isEmpty()) {
			int[] now = queue.poll();
			
			for(int i=0; i<4; i++) {
				int x = now[0]+dx[i];
				int y = now[1]+dy[i];
				
				if(x<0||x>=size||y<0||y>=size) {
					continue;
				}
				
				if(board[x][y]) {
					continue;
				}
				
				board[x][y] = true;
				int[] nextPoint = {x, y};
				queue.add(nextPoint);
			}
		}
		
		return board;
	}
}