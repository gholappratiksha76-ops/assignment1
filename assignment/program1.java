package assignment;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class program1 {

	public static void main(String[] args) {
		
		
		        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		        try {
		           
		            System.out.print("Enter a number to generate its multiplication table: ");
		            int number = Integer.parseInt(reader.readLine());

		            
		            System.out.println("Multiplication Table for " + number + ":");
		            for (int i = 1; i <= 10; i++) {
		                System.out.println(number + " x " + i + " = " + (number * i));
		            }
		        } catch (IOException e) {
		            System.out.println("An error occurred while reading input.");
		        } catch (NumberFormatException e) {
		            System.out.println("Please enter a valid integer.");
		        }
		    }
		}


