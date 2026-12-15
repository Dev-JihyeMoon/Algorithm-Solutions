import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		List<Long> list = new ArrayList<>();
		
		for(int i=0; i<n; i++) {
			StringBuffer str = new StringBuffer(sc.next());
			list.add(Long.parseLong(str.reverse().toString()));
		}
		
		Collections.sort(list);
		
		for(Long i:list) {
			System.out.println(i);
		}

		sc.close();
	}
}
