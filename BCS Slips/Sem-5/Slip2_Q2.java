// Define a class CricketPlayer (name,no_of_innings,no_of_times_notout, totatruns, bat_avg). 
// Create an array of n player objects .Calculate the batting average for each player using static method avg().
// Define a static sort method which sorts the array on the basis of average. Display the player details in sorted order.


import java.util.*;

class CricketPlayer{

    String name;
    int innings, notout, runs;
    double avg;

    public CricketPlayer(String name, int innings, int notout, int runs){
        this.name = name;
        this.innings = innings;
        this.notout = notout;
        this.runs = runs;
    }
}


public class Slip2_Q2 {
    
    public static void average(CricketPlayer[] players){
        for(int i=0; i<players.length; i++){
            int total_out = players[i].innings-players[i].notout;
            players[i].avg = players[i].runs / total_out;
        }
    }

    public static void sortPlayers(CricketPlayer[] players){
        for(int i=0; i<players.length-1; i++){
            int minInd = i;
            for(int j=i+1; j<players.length; j++){
                if(players[minInd].avg > players[j].avg)
                    minInd = j;
            }
            
            CricketPlayer temp = players[minInd];
            players[minInd] = players[i];
            players[i] = temp;
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of player: ");
        int n = sc.nextInt();
        CricketPlayer[] Players = new CricketPlayer[n];
        System.out.println("Enter Details: ");
        System.out.println("Name innings notout runs");
        for(int i=0; i<n; i++){
            Players[i] = new CricketPlayer(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt());
        }

        average(Players);
        sortPlayers(Players);

        System.out.println("Name    Average");
        for(int i=0; i<n; i++){
            System.out.println(Players[i].name +"   "+ Players[i].avg);
        }
        
        sc.close();
    }

}
