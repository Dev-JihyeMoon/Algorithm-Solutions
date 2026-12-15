import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
				
		int subject = Integer.parseInt(bf.readLine());
		float[] score = new float[subject];

		float max=0, sum=0;
		
		String[] scoreList = bf.readLine().split(" ");
		
 		for(int i=0; i<subject; i++) {
 			score[i] = Integer.parseInt(scoreList[i]);
 			
 			if(max<score[i])
 				max = score[i];
		}
 		
 		for(int i=0; i<subject; i++) {
 			score[i] = score[i]/max*100;
 			
 			sum+=score[i];
		}

 		float output = sum/subject;
 		bw.write(output+"");
 		
		bw.close();
	}
}