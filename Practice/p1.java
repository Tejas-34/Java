
// Define an abstract class Staff with protected members id and name. 
// Define a parameterized constructor. Define one subclass OfficeStaff 
// with member department. Create n objects of OfficeStaff and display all details.

import java.util.Scanner;

abstract class Staff{
    protected int id;
    protected String name;

}

class OfficeStaff extends Staff{
    
    String department;
    public void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Id: ");
        int id = sc.nextInt();
        System.out.println("enter Name: ");
        String name = sc.next();

    }

    public void display(){
        System.out.println("ID: "+ this.id + " Name: "+ this.name);
    }
}


class p1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter Limit: ");
        n = sc.nextInt();

        Staff ob = new Staff();
        for(int i=0; i<n; i++){
            ob.accept();
            ob.display();

        }
    }
}
