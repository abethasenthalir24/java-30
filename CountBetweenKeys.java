import java.util.*;

public class CountBetweenKeys {
    public static void main(String[] args) {
        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("A", 10);
        map.put("B", 30);
        map.put("C", 20);
        map.put("D", 50);
        map.put("E", 40);

        String key1 = "B";
        String key2 = "E";

        
        SortedMap<String, Integer> sub = map.subMap(key1, true, key2, true);

        int count = sub.size();

        System.out.println("Elements between " + key1 + " and " + key2 + ": " + count);
        System.out.println("SubMap: " + sub);
    }
}

