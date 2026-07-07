class MyException extends Exception{
    MyException(String msg){
        super(msg);
    }
}



public class exception {
    public static void main(String[] args) throws Exception {
        
        int a[] = new int[3];

        if(a.length<9){
            throw new MyException("Doing something wrong");
        }
        else{
            System.out.println(a.length+" All Good");
        }
    }

}
