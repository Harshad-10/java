// creat emplyoee obj with shared company name using static variables


 public class Employee2 {

    int empId;
    String name;
    static String companyName = "tech solutions";  

    Employee2(int id, String name) {
        this.empId = id;
        this.name = name;
    }

    void display() {
        System.out.println(empId + " " + name + " " + companyName);
    }

    public static void main(String[] args) {

        Employee2 e1 = new Employee2(7, "Harshad");
        Employee2 e2 = new Employee2(10, "Messi");

        e1.display();
        e2.display();
    }
}