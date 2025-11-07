package TaskJAVA;
class Member {
    String name;
    int age;
    String phoneNumber;
    String address;
    double salary;

    void printSalary() {
        System.out.println("Salary: " + salary);
    }
}

// Derived class Employee
class Employee extends Member {
    String specialization;
}

// Derived class Manager
class Manager extends Member {
    String department;
}

public class MemberTask1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Employee emp = new Employee();
	        emp.name = "John";
	        emp.age = 28;
	        emp.phoneNumber = "9876543210";
	        emp.address = "123 Street, City";
	        emp.salary = 50000;
	        emp.specialization = "Software Development";

	        // Create Manager object
	        Manager mgr = new Manager();
	        mgr.name = "Alice";
	        mgr.age = 35;
	        mgr.phoneNumber = "9123456780";
	        mgr.address = "456 Avenue, City";
	        mgr.salary = 80000;
	        mgr.department = "IT Department";

	        // Display Employee details
	        System.out.println("----- Employee Details -----");
	        System.out.println("Name: " + emp.name);
	        System.out.println("Age: " + emp.age);
	        System.out.println("Phone Number: " + emp.phoneNumber);
	        System.out.println("Address: " + emp.address);
	        emp.printSalary();
	        System.out.println("Specialization: " + emp.specialization);

	        // Display Manager details
	        System.out.println("\n----- Manager Details -----");
	        System.out.println("Name: " + mgr.name);
	        System.out.println("Age: " + mgr.age);
	        System.out.println("Phone Number: " + mgr.phoneNumber);
	        System.out.println("Address: " + mgr.address);
	        mgr.printSalary();
	        System.out.println("Department: " + mgr.department);
	    

	}

}
