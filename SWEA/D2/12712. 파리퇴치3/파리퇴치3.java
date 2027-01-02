import java.util.*;
import java.io.*;

public class Solution {

    static int[] plusX = {-1, 0, 1, 0}, plusY = {0, 1, 0, -1};
    static int[] mulX = {-1, 1, 1, -1}, mulY = {-1, -1, 1, 1};

    static int[][] map;
    static int N, nozzle;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());

        for (int t = 1; t <= T; t++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            nozzle = Integer.parseInt(st.nextToken());

            map = new int[N][N];

            // 1. 누락되었던 맵 데이터 입력받기
            for (int i = 0; i < N; i++) {
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < N; j++) {
                    map[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            int answer = 0;

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    int plus = getKill(i, j, plusX, plusY);
                    int mul = getKill(i, j, mulX, mulY);
                    answer = Math.max(answer, Math.max(plus, mul));
                }
            }

            System.out.println("#" + t + " " + answer);
        }

        br.close();
    }

    // 2. 방향 배열을 이용해 중심점 + 4방향으로 (nozzle - 1)칸씩 합산
    public static int getKill(int x, int y, int[] dx, int[] dy) {
        int sum = map[x][y];

        for (int d = 0; d < 4; d++) {
            for (int m = 1; m < nozzle; m++) {
                int nx = x + dx[d] * m;
                int ny = y + dy[d] * m;

                if (nx >= 0 && nx < N && ny >= 0 && ny < N) {
                    sum += map[nx][ny];
                }
            }
        }
        return sum;
    }
}
