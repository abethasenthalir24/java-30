import java.util.*;

public class TreeMapOps {
    public static void main(String[] args) {
        
        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("A", 10);
        map.put("B", 30);
        map.put("C", 20);
        map.put("D", 50);
        map.put("E", 40);

       
        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue())); 

        System.out.println("Top 3 highest values:");
        for (int i = 0; i < 3 && i < list.size(); i++) {
            System.out.println(list.get(i).getKey() + " -> " + list.get(i).getValue());
        }

        
        if (map.size() >= 2) {
            map.pollFirstEntry(); 
            map.pollFirstEntry(); 
        }

        System.out.println("TreeMap after removing lowest two keys: " + map);
    }
}
