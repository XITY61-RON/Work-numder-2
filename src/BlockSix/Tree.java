package BlockSix;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Tree {
    public static void main(String[] args) {
        Set<String> hashSet = new HashSet<>();
        hashSet.add("banana");
        hashSet.add("apple");
        hashSet.add("cherry");
        hashSet.add("date");
        hashSet.add("apple"); 

        System.out.println("HashSet (без порядка): " + hashSet);
        Set<String> treeSet = new TreeSet<>(hashSet);

        System.out.println("TreeSet (отсортировано): " + treeSet);
    }
}
