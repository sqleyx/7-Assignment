import java.util.ArrayList;
import java.util.Scanner;
public class task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<String> words = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String w = in.next();
            words.add(w);
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (words.get(i).startsWith("A")) {
                count++;
            }
        }
        System.out.println(count);
    }
}