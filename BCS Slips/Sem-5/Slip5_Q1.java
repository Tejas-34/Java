// Write a program for multilevel inheritance such that Country is inherited from Continent. 
// State is inherited from Country. 
// Display the place, State, Country and Continent.


import java.util.*;
class Continent{
    String continet;
    public Continent(String con){
        this.continet = con;
    }
}

class Country extends Continent{

    String country;
    public Country(String continent, String country){
            super(continent);
            this.country = country;
    }
}

class State extends Country{
    String state,place;

    public State(String continent, String country, String state, String place){
        super(continent, country);
        this.state = state;
        this.place = place;
    }

    public void display(){
        System.out.println("Details are: ");
        System.out.println("Continent: "+ super.continet);
        System.out.println("Country: " + super.country);
        System.out.println("State: "+ state);
        System.out.println("Place: "+ place);
    }
}


public class Slip5_Q1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Details: ");
        System.out.println("Continent  Country  State  Place");
        State s1 = new State(sc.next(), sc.next(), sc.next(),sc.next());
        s1.display();

        sc.close();

    }
    
}
