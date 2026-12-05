import java.io.*;
import java.util.*;

public class Day1 {
    public static void main(String[] args) {
        // Using User Input
        // Scanner sc = new Scanner(System.in);
        HashMap<Integer, Integer> freq = new HashMap<>();
        try {
            Scanner sc = new Scanner(new File("input1.txt"));
            while(sc.hasNextInt()) {
                int id = sc.nextInt();
                freq.put(id, freq.getOrDefault(id, 0) + 1);
            }
            sc.close();
        } catch(FileNotFoundException e) {
            e.printStackTrace();
        }

        // int n = sc.nextInt();

        // for(int i = 0; i < n; i++) {
        //     int id = sc.nextInt();
        //     freq.put(id, freq.getOrDefault(id, 0) + 1);
        // }

        ArrayList<Map.Entry<Integer, Integer>> list = new ArrayList<>(freq.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        long mostCommon = list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();

        list.sort((a, b) -> a.getValue() - b.getValue());

        long leastCommon = list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();

        System.out.println(leastCommon);
        System.out.println(mostCommon);
    }
}
