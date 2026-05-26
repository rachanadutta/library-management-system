class Student extends Person {
    private String department;

    public Student(int id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Department: " + department);
    }
    
}
