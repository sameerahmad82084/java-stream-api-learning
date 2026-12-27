package IntermediateMethode.GroupByMethode;

public class Employee {

    private int id;
    private String name;
    private String department;
    private int salary;
    private int age;

    public Employee(int id, String name,
                    String department, int salary, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getSalary() { return salary; }
    public int getAge() { return age; }
    public String toString(){
        return this.getName()+
                ","+this.getDepartment()+
               ","+ this.getSalary();
    }
}