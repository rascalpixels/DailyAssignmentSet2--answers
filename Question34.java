public class Question34 {
    public static void main(String[] args) {
        int[] marks = {45, 78, 50, 32, 90};
        int sum = 0;

        for (int mark : marks) {
            sum += mark;
            if (mark >= 50) {
                System.out.println(mark + ": Pass");
            } else {
                System.out.println(mark + ": Fail");
            }
        }

        double average = (double) sum / marks.length;
        System.out.printf("Average mark: %.2f%n", average);
    }
}
