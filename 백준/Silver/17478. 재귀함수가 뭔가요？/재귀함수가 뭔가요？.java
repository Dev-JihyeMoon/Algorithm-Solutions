import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	static StringBuffer sb = new StringBuffer();
	static int N;
	
	final static String text0 = "____";
	final static String text1 = "\"재귀함수가 뭔가요?\"\n";
	final static String[] text2 = {"\"잘 들어보게. 옛날옛날 한 산 꼭대기에 이세상 모든 지식을 통달한 선인이 있었어.\n", 
								   "마을 사람들은 모두 그 선인에게 수많은 질문을 했고, 모두 지혜롭게 대답해 주었지.\n", 
								   "그의 답은 대부분 옳았다고 하네. 그런데 어느 날, 그 선인에게 한 선비가 찾아와서 물었어.\"\n"};
	final static String text3 = "\"재귀함수는 자기 자신을 호출하는 함수라네\"\n";
	final static String text4 = "라고 답변하였지.";
	
	public static void main(String args[]) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		N = Integer.parseInt(br.readLine());
		System.out.print("어느 한 컴퓨터공학과 학생이 유명한 교수님을 찾아가 물었다.\n");
		getSolution1(0);
		getSolution2(N);
		System.out.print(sb.toString());
		br.close();
	}
	
	public static void getSolution1(int i) {
		//System.out.println(i+" "+enter);
		if(i==N) {
			sb.append(String.valueOf(text0.repeat(i)+text1));
			sb.append(String.valueOf(text0.repeat(i)+text3));
			
			return;
		}
	
		sb.append(String.valueOf(text0.repeat(i)+text1));
		sb.append(String.valueOf(text0.repeat(i)+text2[0]));
		sb.append(String.valueOf(text0.repeat(i)+text2[1]));
		sb.append(String.valueOf(text0.repeat(i)+text2[2]));
		
		getSolution1(i+1);
	}
	
	public static void getSolution2(int i) {
		if(i==0) {
			sb.append(String.valueOf(text0.repeat(i)+text4));
			return;
		}
		
		sb.append(String.valueOf(text0.repeat(i)+text4+"\n"));
		getSolution2(i-1);
	}
}
