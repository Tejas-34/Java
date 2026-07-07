import java.util.Scanner;

class Employee{
    int id;
    float salary;
    String name;

    Employee(int id, float sal, String name)
    {
        this.id = id;
        this.salary = sal;
        this.name = name;
    }


}


class Manager extends Employee{
    int bouns;
    Manager(int id, float Sal, String name, int Bon)
    {
        super(id, Sal, name);
        this.bonus = Bon;
    }
}



public class internal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Manager m[] = new Manager[10];
        System.out.println("Enter n:");
        int n = sc.nextInt();

        for(int i=0; i<n; i++)
        {
            System.out.println("ID\tSal\tName\tBonus\n");
            m[i] = new Manager(sc.nextInt(), sc.nextFloat(), sc.next(), sc.nextInt());
        }

    }
}
