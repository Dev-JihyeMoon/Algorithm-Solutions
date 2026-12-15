import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		String input = br.readLine();
		
		int[] count = new int[26];
		int maxAlphabet=0, alphabet=0, max=0;
		boolean overlap = false;
		
		for(int i=0; i<input.length();i++) {
			if(input.charAt(i)-97 < 0) {
				//대문자 인 경우
				alphabet = input.charAt(i)-65;
				count[alphabet]+=1;	
			} else {
				//소문자 인 경우
				alphabet = input.charAt(i)-97;
				count[alphabet]+=1;		
			}
			
			if(maxAlphabet < alphabet) {
				maxAlphabet=alphabet;
			}
		}
		
		for(int i=0; i<26; i++) {
			if(max == count[i]) {
				overlap = true;
			}
			else if(max < count[i]) {
				overlap = false;
				max = count[i];
				maxAlphabet = i;
			}
		}
		
		if(overlap) {
			System.out.print("?");
		} else {
			char output =(char)(maxAlphabet+65);
			System.out.println(output);
		}
	}
}