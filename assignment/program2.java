package assignment;

public class program2 {

	public static void main(String[] args) {
		
		       
		        if (args.length == 0) {
		            System.out.println("Please provide a number as a command-line argument.");
		            return;
		        }

		        try {
		           
		            int number = Integer.parseInt(args[0]);
		            int reversedNumber = 0;

		           
		            while (number != 0) {
		                int digit = number % 10; 
		                reversedNumber = reversedNumber * 10 + digit; 
		                number /= 10; 
		            }

		          
		            System.out.println("Reversed Number: " + reversedNumber);
		        } catch (NumberFormatException e) {
		            System.out.println("Invalid input! Please provide a valid integer.");
		        }
		    }
		}




