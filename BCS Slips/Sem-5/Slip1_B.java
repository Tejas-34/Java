


//Define an abstract class Staff with protected members id and name. 
//Define a parameterized constructor. Define one subclass OfficeStaff with member department. 
//Create n objects of OfficeStaff and display all details.


import java.util.*;

abstract class Staff{
	protected int mId;
	protected String name;
	
	Staff(int id, String name)
	{
		this.mId = id;
		this.name = name;
	}
	
}


class OfficeStaff extends Staff{

	String dep;
	OfficeStaff(int id, String name, String dep) {
		super(id, name);
		this.dep = dep;
		
	}
	
	public void display() {
		System.out.println("Id: "+ super.mId);
		System.out.println("Name: "+ super.name);
		System.out.println("Department: "+ dep);
	}
	
}

public class Slip1_B {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		OfficeStaff members[] = new OfficeStaff[10];
		System.out.println("Enter number of Memebers: ");
		int n  = sc.nextInt();
		
		for(int i=0; i<n; i++)
		{
			System.out.println("ID   Name   Department");
			members[i] = new OfficeStaff(sc.nextInt(), sc.next(), sc.next());
		}
		
		for(int i=0; i<members.length; i++)
		{
			members[i].display();
			System.out.println();
		}

	}

}
