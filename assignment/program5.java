package assignment;

public class program5 {
		
		  
		    private int number;

		    
		    public void MyNumber() {
		        this.number = 0;
		    }

		    
		    public void MyNumber(int number) {
		        this.number = number;
		    }

		  
		    public boolean isNegative() {
		        return this.number < 0;
		    }

		    
		    public boolean isPositive() {
		        return this.number > 0;
		    }

		 
		    public boolean isOdd() {
		        return this.number % 2 != 0;
		    }

		    
		    public boolean isEven() {
		        return this.number % 2 == 0;
		    }

		    
		    public static void main(String[] args) {
		        
		        if (args.length != 1) {
		            System.out.println("Usage: java MyNumber <integer>");
		            return;
		        }

		        try {
		            
		            int inputNumber = Integer.parseInt(args[0]);

		            Number myNumber = new Number(inputNumber);

		           
		            System.out.println("Number: " + inputNumber);
		            System.out.println("Is Negative? " + myNumber.isNegative());
		            System.out.println("Is Positive? " + myNumber.isPositive());
		            System.out.println("Is Odd? " + myNumber.isOdd());
		            System.out.println("Is Even? " + myNumber.isEven());
		        } catch (NumberFormatException e) {
		            System.out.println("Invalid input. Please enter a valid integer.");
		        }
		    }
		}
	

	
