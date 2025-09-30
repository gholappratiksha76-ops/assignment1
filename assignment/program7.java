package assignment;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

public class program7 {

	public static void main(String[] args) {
		

		
		class Account {
		    private int accno;       
		    private String accname;  
		    private double balance; 

		   
		    public Account(int accno, String accname, double balance) {
		        this.accno = accno;
		        this.accname = accname;
		        this.balance = balance;
		    }

		   
		    @SuppressWarnings("unused")
			public String getAccname() {
		        return accname;
		    }

		    public double getBalance() {
		        return balance;
		    }

		    
		    public static void sortAccount(Account[] accounts) {
		        Arrays.sort(accounts, Comparator.comparingDouble(Account::getBalance));
		    }

		    
		    public void display() {
		        System.out.printf("Account No: %d, Name: %s, Balance: %.2f\n", accno, accname, balance);
		    }
		}

		
		
		        Scanner scanner = new Scanner(System.in);

		       
		        System.out.print("Enter the number of accounts: ");
		        int n = scanner.nextInt();
		      

		        Account[] accounts = new Account[n];

		      
		        for (int i = 0; i < n; i++) {
		            System.out.println("Enter details for account " + (i + 1) + ":");
		            System.out.print("Account Number: ");
		            int accno = scanner.nextInt();
		            scanner.nextLine(); 
		            System.out.print("Account Holder Name: ");
		            String accname = scanner.nextLine();
		            System.out.print("Balance: ");
		            double balance = scanner.nextDouble();

		           
		            accounts[i] = new Account(accno, accname, balance);
		        }

		       
		        Account.sortAccount(accounts);

		        
		        System.out.println("\nAccounts sorted by balance:");
		        for (Account account : accounts) {
		            account.display();
		        }

		        scanner.close();
		    }
		}


	
