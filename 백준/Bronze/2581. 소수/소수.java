import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		int m = Integer.parseInt(br.readLine());
		int n = Integer.parseInt(br.readLine());

		int sum=0, min=n;
		
		for(int i=m; i<=n; i++) {
			boolean check = true;
			
			//소수인지 체크
			for(int j=2; j<i; j++) {
				if(i%j == 0) {
					check = false;
					break;
				}
			}
			
			//소수라면 더하기
			if(i!=1 && check) {
				sum+=i;	
				//가장 작은 소수 찾기
				if(min > i) {
					min = i;
				}
			}
		}
		
		if(sum == 0) {
			System.out.print(-1);
		} else {
			System.out.print(sum+"\n"+min);
		}
		br.close();
	}

}