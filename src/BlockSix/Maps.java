package BlockSix;

import java.util.HashMap;
import java.util.Map;

public class Maps {

    public static Map<String, String> createMap() {
        Map<String, String> map = new HashMap<>();
        map.put("Ivanov", "Ivan");
        map.put("Petrov", "Petr");
        map.put("Sidorov", "Ivan");
        map.put("Smirnov", "Alex");
        map.put("Kuznetsov", "Ivan");
        map.put("Popov", "Alex");
        map.put("Vasiliev", "Petr");
        map.put("Sokolov", "Dmitry");
        map.put("Mikhailov", "Ivan");
        map.put("Novikov", "Alex");
        return map;
    }
    public static int getSameFirstNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String firstName : map.values()) {
            counts.put(firstName, counts.getOrDefault(firstName, 0) + 1);
        }
        int count = 0;
        for (int val : counts.values()) {
            if (val > 1) count++;
        }
        return count;
    }
    public static int getSameLastNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String lastName : map.keySet()) {
            counts.put(lastName, counts.getOrDefault(lastName, 0) + 1);
        }
        int count = 0;
        for (int val : counts.values()) {
            if (val > 1) count++;
        }
        return count;
    }
    public static void main(String[] args) {
        Map<String, String> map = createMap();
        System.out.println("Одинаковых имён: " + getSameFirstNameCount(map));
        System.out.println("Одинаковых фамилий: " + getSameLastNameCount(map));
    }
}