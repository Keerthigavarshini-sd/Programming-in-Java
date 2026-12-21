class Student3 {
    private String name;
    private int marks;
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setMarks(int marks) {
        if (marks > 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }
    public int getMarks() {
        return marks;
    }

    public static void main(String[] args) {
        Student3 s = new Student3();
        s.setName("Nila");
        s.setMarks(91);
        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Marks: " + s.getMarks());
    }
}

