public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        manager.addStudent(
            new Student(1, "Ananth", "CSE")
        );

        manager.addStudent(
            new Student(2, "Ravi", "ECE")
        );

        System.out.println("Student Details:");
        manager.displayStudents();
    }
}