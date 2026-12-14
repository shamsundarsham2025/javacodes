import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        // 1. Create a HashMap (Key: String, Value: Integer)
        HashMap<String, Integer> studentMarks = new HashMap<>();

        // 2. Add key-value pairs using put()
        studentMarks.put("Arun", 85);
        studentMarks.put("Priya", 92);
        studentMarks.put("Karthik", 78);
        studentMarks.put("Divya", 95);

        // 3. Access a value using get()
        System.out.println("Priya's Marks: " + studentMarks.get("Priya"));

        // 4. Check if a key exists using containsKey()
        if (studentMarks.containsKey("Arun")) {
            System.out.println("Arun is present in the map.");
        }

        // 5. Update an existing value (overwrites the old value)
        studentMarks.put("Karthik", 82);

        // 6. Remove a key-value pair using remove()
        studentMarks.remove("Divya");

        // 7. Iterate through the HashMap
        System.out.println("\nAll Student Marks:");
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
