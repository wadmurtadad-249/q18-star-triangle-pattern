public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.setName("Patrick");
        student.setAge(21);
        student.setAge(-5);

        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
    }
}
