import java.util.*;
import java.io.*;

public class Solution  {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for(int t=1; t<=T; t++){
            int num = Integer.parseInt(br.readLine());

            String answer = num%2==0?"Alice":"Bob";
            
            System.out.println("#"+t+" "+answer);
        }

        br.close();
    }
}