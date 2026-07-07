import java.util.Scanner;

abstract class Staff{
    protected int m_id;
    protected String name;
    Staff(int id, String name)
    {
        m_id= id;
        this.name = name;
    }
}

class OfficeStaff extends Staff{
    String department;

    OfficeStaff(int id, String name, String dep){
        super(id,name);
        department = dep;

    }

    void display()
    {
        System.out.println("ID: "+ super.m_id);
        System.out.println("Name: "+ super.name);
        System.out.println("Deparatment: "+ this.department);
    }

}

public class abs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Enter n details: ");

        System.out.println("ID   Name   Department");
        for(int i=0; i<n; i++)
        {
            OfficeStaff obj = new OfficeStaff(sc.nextInt(), sc.next(), sc.next());
            obj.display();
        }
        sc.close();
    }
}
