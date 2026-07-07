import java.util.*;

class AgeOutOfBoundException extends Exception{
    AgeOutOfBoundException(String name){
        super("Age of "+ name +" is outside the limits");
    }
}


class Apllicant{
    String name;
    int age;

    Apllicant(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String checkAndGetName() throws AgeOutOfBoundException{
        if(age>=18 && age<=30)
            return name;
        else{
            throw new AgeOutOfBoundException(name);
        }
    }
}


public class ExceptionTest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Apllicant> aList = new ArrayList<>();

        for(int i=0; i<4; i++){
            Apllicant a = new Apllicant(sc.next(), sc.nextInt()); 
            aList.add(a);
        }

        for(Apllicant a: aList){
            try{
                String name = a.checkAndGetName();
                System.out.println(name);
            }
            catch (AgeOutOfBoundException e) {
                System.out.println(e.getMessage());
            }

        }
        sc.close();
    }
        
}
