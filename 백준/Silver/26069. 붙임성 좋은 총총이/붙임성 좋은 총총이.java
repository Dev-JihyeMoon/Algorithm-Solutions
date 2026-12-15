import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.StringTokenizer;


public class Main {

	    public static void main(String[] args) throws IOException {
	        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

	        StringTokenizer st; 

	        HashSet<String> dance = new HashSet();
	        dance.add("ChongChong"); 

	        int N = Integer.parseInt(br.readLine());

	        for(int i = 0; i < N; i++){
	            String[] name = br.readLine().split(" ");

	            if(dance.contains(name[0]) || dance.contains(name[1])){
	                dance.add(name[0]);
	                dance.add(name[1]);
	            }
	        }
	        br.close();

	        bw.write(dance.size() + "\n");
	        bw.flush();
	        bw.close();
	    }

	}