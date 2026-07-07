// Write a Program to print all Prime numbers in an array of ‘n’ elements. (use command line arguments)

/**
 * InnerSlip1_Q1
 */
public interface d {
    void display(int n);
}

class dis implements d{
    public void display(int n)
    {
        System.out.println("Hey..");
    }
}


public class Slip1_Q1 {

    static boolean isPrime(int n){
        if(n<=1)
            return false;
        if(n==2)
            return true;
        else{
            for(int i=2; i<n; i++){
                if(n%i==0)
                    return false;
            }
            return true;
        }
    }

    

    public static void main(String args[]){
        System.out.println("Prime numbers: ");
        for(int i=0; i<args.length; i++){
            if(isPrime(Integer.parseInt(args[i])))
                System.out.print(args[i]+" ");         
        }
    }
}