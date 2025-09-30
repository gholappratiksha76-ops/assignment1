package assignment;
import java.util.Arrays;
public class program3 {

	public static void main(String[] args) {
				
		        int[] array = {5, 2, 8, 1, 3};

		       
		        int sum = 0;
		        for (int num : array) {
		            sum += num;
		        }
		        
		        Arrays.sort(array);
		        
		        System.out.println("Sum of array elements: " + sum);
		        System.out.println("Array elements in ascending order: " + Arrays.toString(array));
		    }
		}


	
