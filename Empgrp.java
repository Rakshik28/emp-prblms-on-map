import java.util.*;

public class Empgrp {
    public static void main(String[] args) {

        Map<String, String> empRole = new LinkedHashMap<>();
        empRole.put("navin", "tl");
        empRole.put("Santhosh", "tl");
        empRole.put("ravi", "hr");
        empRole.put("kiran", "hr");
        empRole.put("Sravan", "manager");
        empRole.put("Pallavi", "manager");

        Map<String, List<String>> grouped = new LinkedHashMap<>();

        for (Map.Entry<String, String> entry : empRole.entrySet()) {
            String emp = entry.getKey();
            String role = entry.getValue();

            grouped.computeIfAbsent(role, r -> new ArrayList<>()).add(emp);
        }

        for (Map.Entry<String, List<String>> e : grouped.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
