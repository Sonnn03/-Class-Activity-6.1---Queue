import java.util.*;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        Queue<Integer> queue = new LinkedList<>();

        String[] ages = input.split(" ");

        for (String age : ages) {
            queue.add(Integer.parseInt(age));
        }

        List<Integer> allowed = new ArrayList<>();
        List<Integer> blocked = new ArrayList<>();

        while (!queue.isEmpty()) {

            int currentAge = queue.remove();

            if (currentAge >= 28 && currentAge <= 118) {
                allowed.add(currentAge);
            } else {
                blocked.add(currentAge);
            }
        }

        System.out.println(allowed);
        System.out.println(blocked);

        sc.close();
    }
}