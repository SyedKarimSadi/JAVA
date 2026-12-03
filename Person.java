public class Person {
    public String name;
    public int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayData() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Teacher teacher = new Teacher("karim", 21, 1000000);
        teacher.displayName();
    }
}

class Teacher extends Person {
    private double Salary;

    public Teacher(String name, int age, double Salary) {
        super(name, age);
        this.Salary = Salary;
    }

    public void displayName() {
        super.displayData();
        System.out.println("Salary: $" + Salary);
    }
}

