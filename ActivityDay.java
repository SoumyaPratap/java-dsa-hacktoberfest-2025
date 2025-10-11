import java.util.*;

public class ActivityDay {
    static class Box {
        int x1, y1, x2, y2;
        int area;
        String word;

        Box(int x1, int y1, int x2, int y2, String word) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
            this.area = (x2 - x1) * (y2 - y1);
            this.word = word;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // grid width
        int M = sc.nextInt(); // grid height
        sc.nextLine();

        int L = sc.nextInt(); // number of partition lines
        sc.nextLine();

        // sets to avoid duplicates
        TreeSet<Integer> verticals = new TreeSet<>();
        TreeSet<Integer> horizontals = new TreeSet<>();
        verticals.add(0); verticals.add(N);
        horizontals.add(0); horizontals.add(M);

        // read partition lines
        for (int i = 0; i < L; i++) {
            String[] line = sc.nextLine().trim().split(" ");
            int x1 = Integer.parseInt(line[0]);
            int y1 = Integer.parseInt(line[1]);
            int x2 = Integer.parseInt(line[2]);
            int y2 = Integer.parseInt(line[3]);
            if (x1 == x2) verticals.add(x1);
            if (y1 == y2) horizontals.add(y1);
        }

        int R = sc.nextInt(); // Raghu's rank
        sc.nextLine();

        String[] words = sc.nextLine().trim().split(" ");

        // sort partition coordinates
        List<Integer> xList = new ArrayList<>(verticals);
        List<Integer> yList = new ArrayList<>(horizontals);
        Collections.sort(xList);
        Collections.sort(yList);

        List<Box> boxes = new ArrayList<>();

        int totalBoxes = (xList.size() - 1) * (yList.size() - 1);
        int totalStrings = words.length;

        // ensure both match, otherwise adjust or warn
        int limit = Math.min(totalBoxes, totalStrings);

        int index = 0;
        for (int y = 0; y < yList.size() - 1 && index < limit; y++) {
            for (int x = 0; x < xList.size() - 1 && index < limit; x++) {
                boxes.add(new Box(
                        xList.get(x),
                        yList.get(y),
                        xList.get(x + 1),
                        yList.get(y + 1),
                        words[index++]
                ));
            }
        }

        if (boxes.size() != words.length) {
            // debugging output (you can remove before submission)
            // System.out.println("Adjusted box count to match number of strings.");
        }

        // sort by rank: area ↓, x1 ↑, y1 ↑
        boxes.sort((b1, b2) -> {
            if (b2.area != b1.area) return b2.area - b1.area;
            if (b1.x1 != b2.x1) return b1.x1 - b2.x1;
            return b1.y1 - b2.y1;
        });

        Box target = boxes.get(R - 1);
        int value = 0;
        for (char ch : target.word.toCharArray()) value += ch;

        System.out.println(value);
    }
}
