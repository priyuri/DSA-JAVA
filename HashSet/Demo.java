package HashSet;
import java.util.*;

public class Demo {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(10);
        hs.add(60);
        hs.add(40);
        hs.add(30);

        System.out.println(hs);
        System.out.println(hs.size());
        if(hs.contains(410)){
            System.out.println("Number exist");
        }else{
            System.out.println("not exist");
        }
        hs.remove(40);
        System.out.println(hs.size());
        hs.clear();
        if(hs.isEmpty()){
            System.out.println("Set is empty");
        }else{
            System.out.println("Its not empty");
        }
    }
}
