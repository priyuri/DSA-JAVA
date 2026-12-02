package HashSet;
import java.util.*;

public class IteratorSet {
    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();
        cities.add("chandrapur");
        cities.add("delhi");
        cities.add("mumbai");
        cities.add("noida");
        cities.add("america");

        //Iterator
        Iterator<String> itr = cities.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next()+" ");
        }

        // for(String city : cities){     //advanced for loop or foreach loop
        //     System.out.print(city+" ");
        // }
    }
}
