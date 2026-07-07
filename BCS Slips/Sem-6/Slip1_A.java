// Write a Java program to display all the alphabets between ‘A’ to ‘Z’ after every 2 seconds.


class Slip1_A{
    public static void main(String args[]) throws InterruptedException{
        for(char i='A'; i<='Z'; i++)
        {
            System.out.println(i);
            Thread.sleep(2000);
        }
    }

}