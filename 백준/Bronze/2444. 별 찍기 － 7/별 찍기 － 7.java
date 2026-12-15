import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int input = Integer.parseInt(br.readLine());
		
		for(int i=1; i<=input; i++) {
			for(int j=input-i; j>0; j--) {
				System.out.print(" ");
			}
			for(int k=0; k<i; k++) {
				System.out.print("*");
			}
			for(int l=1; l<i; l++) {
				System.out.print("*");
			}
			System.out.print("\n");
		}
		
		for(int i=0; i<=input-2; i++) {
			for(int j=0; j<i+1; j++) {
				System.out.print(" ");
			}
			for(int k=input-1; k>i; k--) {
				System.out.print("*");
			}
			for(int l=input-2; l>i; l--) {
				System.out.print("*");
			}
			if(i != input-2) System.out.print("\n");
		}
		
	}
	
}