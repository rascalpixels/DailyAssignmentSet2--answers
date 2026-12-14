public class Question47 {
    public static void main(String[] args) {
        Student student = new Student();
        student.setName("Bob");
        student.setAge(-5);
        student.setAge(21);

        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
    }
}
