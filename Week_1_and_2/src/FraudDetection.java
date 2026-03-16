import java.util.*;

public class FraudDetection {
    public static void findFraudulentPairs(int[] transactions, int target) {
        Map<Integer, Integer> map = new HashMap<>(); // Value -> Index

        for (int i = 0; i < transactions.length; i++) {
            int complement = target - transactions[i];
            if (map.containsKey(complement)) {
                System.out.println("Fraud Alert! Pair found: " + transactions[i] + " & " + complement);
            }
            map.put(transactions[i], i);
        }
    }

    public static void main(String[] args) {
        int[] dailyTrans = {100, 500, 200, 300, 800};
        int suspiciousSum = 500;
        findFraudulentPairs(dailyTrans, suspiciousSum);
    }
}
