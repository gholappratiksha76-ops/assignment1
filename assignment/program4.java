package assignment;

import java.time.chrono.MinguoDate;

public class program4 {

	
		
		
		    private int dd; 
		    private int mm; 
		    private int yy; 

		    
		    public void MyDate() {
		        this.dd = 1; 
		        this.mm = 1; 
		        this.yy = 2000;
		    }

		    public void MyDate(int dd, int mm, int yy) {
		        this.dd = dd; 
		        this.mm = mm; 
		        this.yy = yy;
		    }

		    
		    public void displayDate() {
		        System.out.printf("%02d-%02d-%02d\n", this.dd, this.mm, this.yy);
		    }

		   
		    public static void main(String[] args) {
		       
		        MinguoDate defaultDate = new MinguoDate(null);
		        System.out.print("Default Date: ");
		        defaultDate.displayDate();

		       
		        MyDate customDate = new MinguoDate(21, 8, 2025);
		        System.out.print("Custom Date: ");
		        customDate.displayDate();
		    }
		

	}

