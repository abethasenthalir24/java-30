import java.util.*;

public class RemoveLowestKeys {
    public static void main(String[] args) {
        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("A", 10);
        map.put("B", 30);
        map.put("C", 20);
        map.put("D", 50);
        map.put("E", 40);

        System.out.println("Original TreeMap: " + map);

        
        if (map.size() >= 2) {
            map.pollFirstEntry(); 
            map.pollFirstEntry(); 
        }

        System.out.println("TreeMap after removing lowest two keys: " + map);
    }
}

