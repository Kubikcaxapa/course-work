public class Main {
    public void main (String[] args){
        EmployeeBook book = new EmployeeBook();
        System.out.println(book.add(new Employee(1, "Иванов", 100)));
        System.out.println((book.add(new Employee(2, "Захаров", 150))));
        System.out.println(book.add(new Employee(3, "Алексеев", 200)));
        System.out.println(book.add(new Employee(4, "Чистяков", 250)));
        System.out.println(book.add(new Employee(5,"Карпов", 300)));
        System.out.println(book.add(new Employee(1,"Александров", 350)));
        System.out.println(book.add(new Employee(2, "Петрова", 400)));
        System.out.println(book.add(new Employee(3, "Синицын", 450)));
        System.out.println(book.add(new Employee(4, "Антонов", 50)));
        System.out.println(book.add(new Employee(5, "Семенов", 100)));
        System.out.println(book.add(new Employee(1, "Тест", 100))); //тестовый
        EmployeeBook empty = new EmployeeBook();
        System.out.println(empty.averageSalary());
        empty.printAll();
        System.out.println(empty.getByld(1));
        System.out.println(empty.contains(new Employee(1, "X", 100)));
        book.printAll();
        System.out.println(book.averageSalary());
        book.printTaxes("PROPORTIONAL");
        book.printTaxes("PROGRESSIVE");
        book.indexDepartament(1, 10);
        book.printAll();
        book.printFirstRicher(2, 200);
        book.printPoor(200, 3);
        System.out.println(book.contains(new Employee(3, "Test", 110)));
        System.out.println(book.contains(new Employee(3, "Test", 999)));
        System.out.println(book.getByld(5));
        System.out.println(book.getByld(99));
    }
}
class Employee {
    private String name;
    private int department;
    private int salary;
    private int id;
    private static int counter = 1;
    public String getName() {
        return this.name;
    }
    public void setDepartment(int department) {
        this.department = department;
    }
    public int getSalary () {
        return this.salary;
    }
    public int getDepartment (){
        return this.department;
    }
    public int getId () {
        return this.id;
    }
    public void setSalary (int salary) {
        this.salary = salary;
    }
    Employee(int department,String name, int salary) {
        this.department = department;
        this.name = name;
        this.salary = salary;
        this.id = counter;
        counter++;
    }
    public void printShortInfo() {
        System.out.println(name + " - " + salary);
    }
    @Override
    public String toString() {return department + ", " + name + ", " + salary + ", " + id;}
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object== null || getClass() != object.getClass()) return false;
        Employee other = (Employee) object;
        return this.salary == other.salary;
    }
}
class EmployeeBook {
    Employee[] employees = new Employee[10];
    public boolean add(Employee e) {
        for (int i = 0; i< employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = e;
                return true;
            }
        }
        return false;
    }
    public void printAll() {
        for (Employee e: employees) {
            if (e == null) continue;
            System.out.println(e);
        }
    }
    public double averageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee e : employees) {
            if (e == null) break;
            sum += e.getSalary();
            count++;
        }
        if(count == 0) return 0;
        return (double) sum / count;
    }
    public void printTaxes(String type) {
        for (Employee e : employees) {
            if (e == null) break;
            int percent;
            switch (type) {
                case "PROPORTIONAL":
                    percent = 13;
                    break;
                case "PROGRESSIVE":
                    if (e.getSalary() <= 150) {
                        percent = 13;
                    }  else if (e.getSalary() <= 350) {
                        percent = 17;
                    } else {
                        percent = 21;
                    }
                    break;
                default:
                    percent=0;
            }
            System.out.println(e.getName() + " налог " + e.getSalary()*percent/100);
        }
    }
    public void indexDepartament(int departament, int percent) {
        for (Employee e: employees) {
            if (e == null) continue;
            if (e.getDepartment() != departament) continue;
            e.setSalary(e.getSalary() + e.getSalary()* percent /100);
        }
    }
    public void printFirstRicher(int department, int salary) {
        for (int i = 0; i < employees.length; i++) {
            Employee e = employees[i];
            if (e == null) break;
            if (e.getDepartment() == department && e.getSalary() > salary) {
                System.out.println("Номер в списке: " + (i + 1));
                e.printShortInfo();
                break;
            }
        }
    }
    public void printPoor(int wage, int employeeNumber) {
        int i = 0;
        int printed = 0;
        while (i < employees.length && employees[i] != null) {
            if (employees[i].getSalary() < wage) {
                employees[i].printShortInfo();
                printed++;
                if(printed == employeeNumber) break;
            }
            i++;
        }
    }
    public boolean contains (Employee e){
        for (Employee emp: employees) {
            if (emp != null && emp.equals(e)) return true;
        }
        return false;
    }
    Employee getByld(int id) {
        for (Employee e: employees) {
            if(e == null) break;
            if(e.getId() == id) return e;
        }
        return null;
    }
}