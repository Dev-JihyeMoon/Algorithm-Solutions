import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String input = br.readLine();
		String[] check = new String[2];

		int center = (input.length()/2); //0:단어 앞부분, 1: 단어 뒷부분
		
		//가운데를 기준으로 단어 분리
		if(input.length()%2 == 1) { 
			//홀수 단어일 경우
			check[0] = input.substring(0, center);
			check[1] = input.substring(center+1, input.length());
		} else {
			//짝수 단어일 경우
			check[0] = input.substring(0, center);
			check[1] = input.substring(center, input.length());
		}
		
		//단어 뒷부분 순서 역순으로 변경
		StringBuffer sb = new StringBuffer(check[1]);
		check[1] = sb.reverse().toString();
		
		//비교
		if(check[0].equals(check[1])) {
			System.out.print(1);
		} else {
			System.out.print(0);
		}
	}
}