import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
public class hashing{

    public static void main(String[] args){
        HashSet<String> fruits = new HashSet<String>();

        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Apple");
        fruits.add("Banana");
        
        
        var set1 = new TreeSet<>(fruits);

        System.out.println(set1);
        
        Iterator<String> it = fruits.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        
    }
}
