public class UndergraduateStudent extends Student {
    private final int creditHours;
    private final double scholarshipAmount;

    // Private constructor so only the Builder can create the object [cite: 5, 291]
    private UndergraduateStudent(Builder builder) {
        this.studentId = builder.studentId;
        this.name = builder.name;
        this.email = builder.email;
        this.department = builder.department;
        this.creditHours = builder.creditHours;
        this.scholarshipAmount = builder.scholarshipAmount;
    }

    @Override
    public double calculateTuition() {
        // Example: R1000 per credit hour minus scholarship
        return (creditHours * 1000) - scholarshipAmount;
    }

    @Override
    public String getStudentType() {
        return "Undergraduate Student"; // [cite: 287]
    }

    @Override
    public void displayStudentDetails() {
        System.out.println("----- " + getStudentType() + " -----");
        System.out.println("ID: " + studentId + "\nName: " + name + "\nDept: " + department);
        System.out.println("Total Tuition: R" + calculateTuition());
        System.out.println("------------------------------------");
    }

    // Static Inner Builder Class [cite: 120, 121]
    public static class Builder {
        private String studentId, name, email, department;
        private int creditHours;
        private double scholarshipAmount;

        public Builder id(String id) { this.studentId = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder dept(String dept) { this.department = dept; return this; }
        public Builder credits(int credits) { this.creditHours = credits; return this; }
        public Builder scholarship(double amount) { this.scholarshipAmount = amount; return this; }

        public UndergraduateStudent build() {
            return new UndergraduateStudent(this);
        }
    }
}