// Define an abstract class Staff with protected members id and name. 
// Define a parameterized constructor. Define one subclass OfficeStaff with member department. 
// Create n objects of OfficeStaff and display all details.


abstract class Staff{
    protected int mid;
    protected String name;

    public Staff(int mid, String name){
            this.mid = mid;
            this.name = name;
    }
}

class OfficeStaff extends Staff{

        String department;
        public OfficeStaff(int mid, String name, String department){
            super(mid,name);
            this.department = department;
        }

        public void display(){
            System.out.println("Member Id: "+ super.mid);
            System.out.println("Name: "+ super.name);
            System.out.println("Department: "+ this.department);
            System.out.println();
        }
}

public class Slip1_Q2 {
    public static void main(String[] args) {
        OfficeStaff m1 = new OfficeStaff(1, "Tejas", "Al/ML");
        OfficeStaff m2 = new OfficeStaff(2, "James", "Sales & Marketing");
        OfficeStaff m3 = new OfficeStaff(3, "Jhon", "Operations");

        m1.display();
        m2.display();
        m3.display();

    }    
}
