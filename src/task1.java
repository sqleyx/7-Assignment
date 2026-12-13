import java.util.ArrayList;
import java.util.Scanner;
public class task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            numbers.add(a);
        }
        for (int i = 0; i < n; i++) {
            if (numbers.get(i) < 0) {
                numbers.set(i, 0);
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(numbers.get(i) + (i < n - 1 ? " " : ""));
        }
        System.out.println();
    }
}
