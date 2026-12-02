package HashSet;

import java.util.*;

public class linkedSet {
    public static void main(String[] args) {
        LinkedHashSet<String> names = new LinkedHashSet<>();
        names.add("Mayuri");
        names.add("Om");
        names.add("laiba");
        names.add("Aarti");

        System.out.print(names+" ");
        System.out.println();
        names.remove("Om");
        Iterator<String>itr = names.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next()+" ");
        }
        System.out.println();
        System.out.println(names.isEmpty());
        System.out.println(names.size());
    }
}
