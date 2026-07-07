// Write a program to read the First Name and Last Name of a person, his weight and height using command line arguments. 
// Calculate the BMI Index which is defined as the individual's body mass divided by the square of their height.
// (Hint : BMI = Wts. In kgs / (ht)2)




public class Slip2_Q1 {
    public static void main(String[] args) {
        System.out.println("Name: "+ args[0] + " "+ args[1]);

        double weight = Double.parseDouble(args[2]);
        double height = Double.parseDouble(args[3]);
        System.out.println("BMI: "+ (weight / (height*height)));
    }
}
