import java.util.*;

public class Slip3_Q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of cities: ");
        int n = scanner.nextInt();
        String[] cities = new String[n];
        scanner.nextLine();

            
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the name of city " + (i + 1) + ": ");
                cities[i] = scanner.nextLine();
        }
            
            Arrays.sort(cities);
            System.out.println("Cities in descending order:");
            for (String city : cities) {
                System.out.println(city);
        }

        scanner.close();
    }
    
}
