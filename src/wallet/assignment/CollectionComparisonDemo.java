package wallet.assignment;


import java.util.*;


public class CollectionComparisonDemo {


    public static void run() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();


        for (int i = 0; i < 10000; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }


        arrayList.get(5000); // Fast
        linkedList.get(5000); // Slow


        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> treeMap = new TreeMap<>();


        hashMap.put(3, "C");
        hashMap.put(1, "A");
        hashMap.put(2, "B");


        treeMap.putAll(hashMap);


        System.out.println(hashMap); // No order
        System.out.println(treeMap); // Sorted order


        Set<String> set = new HashSet<>();
        set.add("TXN1");
        set.add("TXN1");
        set.add("TXN2");


        System.out.println(set); // No duplicates
    }
}

