import java.util.*;
public class Countemp {
    public static void main(String[] args) {

        Map<String, String> empRole = new LinkedHashMap<>();
        empRole.put("navin", "tl");
        empRole.put("Santhosh", "tl");
        empRole.put("ravi", "hr");
        empRole.put("kiran", "hr");
        empRole.put("Sravan", "manager");
        empRole.put("Pallavi", "manager");

        Map<String, Integer> countMap = new LinkedHashMap<>();

        for (String role : empRole.values()) {
            countMap.put(role, countMap.getOrDefault(role, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
    }
}

}
