import java.util.*;

public class MapWithCollection {
    public static void main(String[] args) {
        // Creating a LinkedHashMap with country names as keys and player lists as values
        LinkedHashMap<String, ArrayList<String>> l = new LinkedHashMap<>();

        ArrayList<String> ind = new ArrayList<>();
        ind.add("Rohit");
        ind.add("Virat");
        ind.add("MSD");

        ArrayList<String> aus = new ArrayList<>();
        aus.add("Smith");
        aus.add("Warner");
        aus.add("Cummins");

        // Adding lists to the map
        l.put("India", ind);
        l.put("Australia", aus);

        // Printing the map entries
        Set<Map.Entry<String, ArrayList<String>>> set = l.entrySet();
        for (Map.Entry<String, ArrayList<String>> obj : set) {
            String key = obj.getKey();
            ArrayList<String> val = obj.getValue();
            System.out.println("Player list of = " + key);
            for (String name : val) {
                System.out.println(name);
            }
        }
    }
}
