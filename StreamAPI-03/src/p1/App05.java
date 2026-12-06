package p1;

/*
 7 : Ex
 
class Employee {
    private String name;
    private int salary;
    private String department;


}

List<Employee> employees = Arrays.asList(
    new Employee("Ram", 60000, "IT"),
    new Employee("Shyam", 45000, "HR"),
    new Employee("Amit", 70000, "IT"),
    new Employee("Ravi", 50000, "Finance"),
    new Employee("Neha", 80000, "HR")
);


1. Filter employees with salary > 50,000

2. Get employee names only

3 :IT Department Employees

4 :Get names of employees who belong to "IT" department

 */

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
	private String name;
	private int salary;
	private String department;

	public Employee(String name, int salary, String department) {
		super();
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + ", department=" + department + "]";
	}
	
	

}

public class App05 {
	public static void main(String[] args) {
		
	
		List<Employee> list = new ArrayList<>();

		Employee e1 = new Employee("Amit", 70000, "IT");

		Employee e2 = new Employee("Sham", 50000, "Finance");
		Employee e3 = new Employee("Sandip", 60000, "IT");
		Employee e4 = new Employee("Rohit", 80000, "HR");

		list.add(e1);
		list.add(e2);
		list.add(e3);
		list.add(e4);

//		1. Filter employees with salary > 50,000
		List<Employee> greaterSalary = list.stream().filter(ls -> ls.getSalary() > 50000).collect(Collectors.toList());

		System.out.println(greaterSalary);

//		2. Get employee names only
		List<String> name = list.stream().map(ls -> ls.getName()).collect(Collectors.toList());

		System.out.println(name);
		
		
//	    3 :IT Department Employees
		List<Employee> ITEmp = list.stream().filter(ls -> ls.getDepartment().equals("IT")).collect(Collectors.toList());

		System.out.println(ITEmp);
		

//      4 :Get names of employees who belong to "IT" department
		List<String> nameIT = list.stream().filter(ls -> ls.getDepartment().equals("IT")).map(ls -> ls.getName()).collect(Collectors.toList());

		System.out.println(nameIT);
		
		
		
		
		
		
		
		
		

	}

}
