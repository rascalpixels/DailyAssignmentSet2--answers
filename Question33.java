public class Question33 {
    public static void main(String[] args) {
        int[] numbers = {35, 72, 50, 91, 18, 64};
        int count = 0;

        for (int num : numbers) {
            if (num > 50) {
                count++;
            }
        }

        System.out.println("Values greater than 50: " + count);
    }
}
