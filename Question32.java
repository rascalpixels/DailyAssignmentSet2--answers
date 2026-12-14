public class Question32 {
    public static void main(String[] args) {
        int[] numbers = {14, 67, 23, 89, 45};
        int largest = numbers[0];

        for (int num : numbers) {
            if (num > largest) {
                largest = num;
            }
        }

        System.out.println("Largest value: " + largest);
    }
}
