import java.io.*;
import java.util.Scanner;
public class Day2 {
    public static void main(String[] args) {
        StringBuffer instructs = new StringBuffer();
        try {
            Scanner sc = new Scanner(new File("input2.txt"));
            instructs.append(sc.nextLine());
            sc.close();
        } catch(FileNotFoundException e) {
            e.printStackTrace();
        }

        String init = "roygbv";
        int total = 0;
        int j = 0;

        for(int i = 0; i < instructs.length(); i++) {
            char instruct = instructs.charAt(i);
            boolean found = false;
            int currentDistance = 0;

            while(!found) {
                j = (j + 1) % 6;
                currentDistance++;

                if(init.charAt(j) == instruct) {
                    found = true;
                }
            }

            total += currentDistance;
        }

        System.out.println(total);
    }
}
