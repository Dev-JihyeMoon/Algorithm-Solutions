import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());

        int answer = 0;
        HashSet<String> chat = new HashSet<>();

        for(int i=0; i<t; i++){
            String input = br.readLine();

            if(input.equals("ENTER")){
                answer += chat.size();
                chat.clear();
                continue;
            }

            chat.add(input);
        }

        answer += chat.size();
        
        System.out.print(answer);
        br.close();
    }
}