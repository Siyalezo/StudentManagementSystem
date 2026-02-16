public class GraduateStudent extends Student {
    private final boolean isResearchAssistant;
    private final double stipend;

    private GraduateStudent(Builder builder) {
        this.studentId = builder.studentId;
        this.name = builder.name;
        this.email = builder.email;
        this.department = builder.department;
        this.isResearchAssistant = builder.isResearchAssistant;
        this.stipend = builder.stipend;
    }

    @Override
    public double calculateTuition() {
        // Example: Flat rate of R20,000; RA's get their stipend deducted from fees
        double baseFee = 20000;
        return isResearchAssistant ? (baseFee - stipend) : baseFee;
    }

    @Override
    public String getStudentType() {
        return "Graduate Student"; // [cite: 288]
    }

    @Override
    public void displayStudentDetails() {
        System.out.println("----- " + getStudentType() + " -----");
        System.out.println("ID: " + studentId + "\nName: " + name + "\nDept: " + department);
        System.out.println("RA Status: " + (isResearchAssistant ? "Yes" : "No"));
        System.out.println("Final Fees: R" + calculateTuition());
        System.out.println("--------------------------------");
    }

    public static class Builder {
        private String studentId, name, email, department;
        private boolean isResearchAssistant;
        private double stipend;

        public Builder id(String id) { this.studentId = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder dept(String dept) { this.department = dept; return this; }
        public Builder isRA(boolean isRA) { this.isResearchAssistant = isRA; return this; }
        public Builder stipend(double stipend) { this.stipend = stipend; return this; }

        public GraduateStudent build() {
            return new GraduateStudent(this);
        }
    }
}