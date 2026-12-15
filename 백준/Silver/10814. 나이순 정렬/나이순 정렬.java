import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
	public static void main(String[] args) throws IOException {		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			
		int n = Integer.parseInt(br.readLine());
		
		String[][] member = new String[n][2];

		for(int i=0; i<n; i++) {
			member[i] = br.readLine().split(" ");
		}
		
		Arrays.sort(member, new Comparator<String[]>() {

			@Override
			public int compare(String[] o1, String[] o2) {
				
				if(o1[0] == o2[0]) {
					return 1;
				} else {
					return Integer.parseInt(o1[0])-Integer.parseInt(o2[0]);
				}
				
			}
		});
		
		for(int i=0; i<n; i++) {
			System.out.println(member[i][0]+" "+member[i][1]);
		}
		br.close();
		
		
	}
}
