import java.util.*;

public class MessVoice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> complaints = new HashMap<>();

        complaints.put("Food", 0);
        complaints.put("WiFi", 0);
        complaints.put("Water", 0);
        complaints.put("Cleanliness", 0);
        complaints.put("Maintenance", 0);

        System.out.println("===== MESSVOICE =====");
        System.out.println("HOSTEL FEEDBACK ANALYZER");

        System.out.print("Enter number of feedbacks: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter feedback " + i + ": ");
            String feedback = sc.nextLine().toLowerCase();

            if (feedback.contains("food")) {
                complaints.put("Food", complaints.get("Food") + 1);
            } else if (feedback.contains("wifi")) {
                complaints.put("WiFi", complaints.get("WiFi") + 1);
            } else if (feedback.contains("water")) {
                complaints.put("Water", complaints.get("Water") + 1);
            } else if (feedback.contains("clean")) {
                complaints.put("Cleanliness",
                        complaints.get("Cleanliness") + 1);
            } else if (feedback.contains("room")) {
                complaints.put("Maintenance",
                        complaints.get("Maintenance") + 1);
            }
        }

        System.out.println("\n===== FEEDBACK ANALYSIS =====");

        String highest = "None";
        int max = 0;

        for (String key : complaints.keySet()) {
            int count = complaints.get(key);

            System.out.println(key + ": " + count + " complaints");

            if (count > max) {
                max = count;
                highest = key;
            }
        }

        if (max > 0) {
            System.out.println("\nMost common complaint: " + highest);
        } else {
            System.out.println("\nNo matching complaints found.");
        }

        sc.close();
    }
}
