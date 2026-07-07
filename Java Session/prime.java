// Write a Program to print all Prime numbers 
// in an array of ‘n’ elements.
// (use command line arguments)

class prime{
    static int count = 0;
    public static void main(String args[]){
        for(int i=0; i<args.length; i++){

            if(isPrime(Integer.parseInt(args[i]))==1){
                System.out.print(args[i]+" ");
            }
            count++;
        }
    }



    static public int isPrime(int num)
    {
        if(num<2){
            return 0;
        }
        for(int i=2; i< num; i++)
        {
            if(num%i==0)
            {
                return 0;
            }
        }
        return 1;
    } 
}

