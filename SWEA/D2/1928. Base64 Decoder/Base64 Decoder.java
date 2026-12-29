import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		int t = Integer.parseInt(br.readLine());
	
		for(int i=1; i<=t; i++) {
			String n = br.readLine();
			
			String answer = decoding(n);
			
			bw.write("#"+i+" "+answer+"\n");
		}
		bw.flush();
		bw.close();
		br.close();
	}
	
	public static String decoding(String n) {
		/*
		 * 1. 각 글자를 표 숫자로 변환한다. 
		 * 3. 표 숫자를 6자리 2진수로 변환한다. 
		 * 4. 이진수를 8자리씩 끊어 숫자로 변환한다. 
		 * 5. 숫자를 아스키코드로 변환하여 문자화한다. 
		 * 6. 다 된 문자열을 리턴한다. 
		 */
		int[] temp01 = step01(n);
		int[] temp02 = step02(temp01);
		String answer = step03(temp02);
		
		return answer;
	}
	
	// Step01. 각 글자를 표의 숫자로 변환
	public static int[] step01(String n) {
		int[] answer = new int[n.length()];
		
		for(int i=0; i<n.length(); i++) {
			int temp = (int)n.charAt(i);
			
			//대문자 일 경우, 소문자 일 경우, 숫자일 경우, 특수 문자일 경우
			
			if(65<=temp && temp<=90) {
				answer[i] = temp - 65;
			} else if(97<=temp && temp<=122) {
				answer[i] = temp - 97 + 26;
			} else if(48<=temp && temp<=57) {
				answer[i] = temp + 4;
			} else if(temp == 43) {
				answer[i] = 62;
			} else if(temp == 47) {
				answer[i] = 63;
			}
		}
		
		
		return answer;
	}
	
	// Step 02. 숫자를 6자리 2진수로 변환 후 2진수를 8자리씩 끊어 10진수로 변환
	public static int[] step02(int[] n) {
		List<Integer> list = new ArrayList<>();
		String binary = "";
		
		for(int i=1; i<=n.length; i++) {
			String temp = Integer.toBinaryString(n[i-1]);
			
			if(temp.length() < 6) {
				for(int j=0; j<6-temp.length(); j++) {
					binary+="0";
				}
			}
			binary = binary + temp;
			
		}
		
		while(true) {
			String temp = binary.substring(0, 8);
			list.add(Integer.parseInt(temp, 2));
			if(binary.length() == 8) {
				break;
			}
			
			binary = binary.substring(8, binary.length());
			
		}
		return list.stream().mapToInt(i -> i).toArray();
	}
	
	// Step 03. 2진수 수를 문자열로 변환
	public static String step03(int[] n) {
		String answer = "";
		for(int i:n) {
			answer += (char)i;
		}
		
		return answer;
	}
	
}
