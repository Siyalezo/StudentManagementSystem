public class Main {
    public static void main(String[] args) {
        // Create Undergraduate using Builder [cite: 122, 314]
        Student undergrad = new UndergraduateStudent.Builder()
                .id("UG2024-01")
                .name("Alice Smith")
                .email("alice@uni.ac.za")
                .dept("Engineering")
                .credits(120)
                .scholarship(5000.0)
                .build();

        // Create Graduate using Builder [cite: 122, 314]
        Student grad = new GraduateStudent.Builder()
                .id("GR2024-99")
                .name("Dr. Bob")
                .email("bob@uni.ac.za")
                .dept("Science")
                .isRA(true)
                .stipend(12000.0)
                .build();

        // Polymorphism in action: calling same method on different types [cite: 281, 315]
        undergrad.displayStudentDetails();
        grad.displayStudentDetails();
    }
}