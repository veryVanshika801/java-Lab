public class insertion1 {
    public static void main(String[] args) {
        int[] marks = {72, 95, 60, 88, 95};

        for (int i = 1; i < marks.length; i++) {
            int current = marks[i];
            int j = i - 1;

            while (j >= 0 && marks[j] < current) {
                marks[j + 1] = marks[j];
                j--;
            }
            marks[j + 1] = current;
        }

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Rank " + (i + 1) + ": " + marks[i]);
        }
    }
} {
    
}
