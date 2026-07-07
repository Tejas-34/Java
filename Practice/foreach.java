import java.util.ArrayList;
import java.util.stream.Stream;

public class foreach {
    
    public static void main(String[] args) {
        String[] fruits = {"Mango", "Orange", "Apple", "Banana", "Pineapple"};
        ArrayList<String> fruitList =  new ArrayList<String>();
        
        for (String fruit : fruits) {
            fruitList.add(fruit);
        }

        Stream.of(fruits).map(fruit->fruit.length()).filter(len -> len%2==1).forEach(fruit -> System.out.println(fruit));
    }

}
