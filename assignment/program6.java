package assignment;
import java.util.Scanner;

public class program6 {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		
		
		class Employee {
		    private String name;
		    private double salary;

		   
		    public String getName() {
		        return name;
		    }

		
		    public double getSalary() {
		        return salary;
		    }

		   
		    public void displayDetails() {
		        System.out.println("Name: " + name + ", Salary: " + salary);
		    }
		}

		
		
		        Scanner scanner = new Scanner(System.in);

		      
		        Employee[] employees = new Employee[5];

		        
		        System.out.println("Enter details for 5 employees:");
		        for (int i = 0; i < employees.length; i++) {
		            System.out.print("Enter name for employee " + (i + 1) + ": ");
		            String name = scanner.nextLine();

		            System.out.print("Enter salary for employee " + (i + 1) + ": ");
		            double salary;

		          
		            while (true) {
		                try {
		                    salary = Double.parseDouble(scanner.nextLine());
		                    if (salary < 0) {
		                        throw new IllegalArgumentException("Salary cannot be negative.");
		                    }
		                    break;
		                } catch (NumberFormatException e) {
		                    System.out.print("Invalid input. Please enter a valid number for salary: ");
		                } catch (IllegalArgumentException e) {
		                    System.out.print(e.getMessage() + " Please enter a valid salary: ");
		                }
		            }

		           
		        }

		        System.out.println("\nEmployee Details:");
		        for (Employee employee : employees) {
		            employee.displayDetails();
		        }

		        scanner.close();
		    }
		}

	
