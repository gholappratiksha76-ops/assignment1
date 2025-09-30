package assignment;
import java.util.*;
public class program8 {

	public static void main(String[] args) {
		class person
		{
			int pid,age;
			String pname,gender;
			person()
			{
				
			}
			person(int p,int a,String pname,String gen)
			{
				this.pid=p;
				this.age=a;
				this.pname=pname;
				this.gender=gen;
			}
			public String toString()
			{
				System.out.println("Person id is :"+pid);
				System.out.println("Person Age is :"+age);
				System.out.println("Person Name is :"+pname);
				System.out.println("Person gender is :"+gender);
				return "true";
			}
			public static void main(String args[])
			{
				Scanner sc=new Scanner(System.in);
				System.out.println("Enter How many Person details you want to store ?");
				int n=sc.nextInt();
				person p[]=new person[n];
				for(int i=0;i<n;i++)
				{
					System.out.println("Enter Person Id :");
					int pid=sc.nextInt();
					System.out.println("Enter Person Age :");
					int age=sc.nextInt();
					System.out.println("Enter Person Name :");
					String name=sc.next();
					System.out.println("Enter Person gender :");
					String gender=sc.next();
				
					p[i]=new person(pid,age,name,gender);
					
				}
				for(int i=0;i<n;i++)
				{
					System.out.println("**********Person Details are ***********");
					
					p[i].toString();
				}
				
			}
		
	


