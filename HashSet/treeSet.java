package HashSet;

import java.util.TreeSet;

public class treeSet {
    public static void main(String[] args) {
        TreeSet<Integer>numbers = new TreeSet<>();
        numbers.add(5);
        numbers.add(3);
        numbers.add(1);
        numbers.add(2);
        numbers.add(6);
        System.out.println(numbers);

        numbers.remove(3);

        for(Integer num : numbers){
            System.out.println(num);
        }
        System.out.println("Size of my set is : "+numbers.size());
        numbers.clear();
        System.out.println(numbers.isEmpty());
    }
}
