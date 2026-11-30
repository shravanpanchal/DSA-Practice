
/*
 * TIME BASED KEY-VALUE STORE
 *
 * Design a time-based key-value data structure that can store
 * multiple values for the same key at different timestamps.
 *
 * Implement two methods:
 *
 * set(key, value, timestamp):
 * Stores the key and value at the given timestamp.
 *
 * get(key, timestamp):
 * Returns the value associated with the largest timestamp
 * that is less than or equal to the given timestamp.
 *
 * If no such timestamp exists, return an empty string.
 *
 *
 * Example:
 *
 * Input:
 *
 * set("love", "high", 1)
 * set("love", "low", 4)
 * set("love", "mid", 10)
 *
 * get("love", 10)  -> "mid"
 * get("love", 12)  -> "mid"
 * get("love", 2)   -> "high"
 * get("love", 0)   -> ""
 *
 *
 * APPROACH:
 *
 * 1. Use HashMap<String, ArrayList<Pair>>.
 * 2. Each key stores a list of timestamp-value pairs.
 * 3. Use computeIfAbsent() to create a list if the key
 *    does not already exist.
 * 4. Append each new Pair to the corresponding ArrayList.
 * 5. Timestamps are already in strictly increasing order
 *    for each key, so sorting is not required.
 * 6. Use Binary Search to find the rightmost timestamp
 *    that is less than or equal to the requested timestamp.
 * 7. Return the corresponding value.
 * 8. If the key does not exist or no valid timestamp
 *    is found, return an empty string.
 *
 *
 * BINARY SEARCH PATTERN:
 *
 * Upper Bound - 1
 *
 * Find the maximum index i such that:
 *
 * arr[i].timestamp <= target timestamp
 *
 * If a valid timestamp is found:
 *
 *     left = mid + 1;
 *
 * Otherwise:
 *
 *     right = mid - 1;
 *
 * After the loop, right represents the answer index.
 *
 *
 * TIME COMPLEXITY:
 *
 * set(): O(1) amortized
 * get(): O(log n)
 *
 * SPACE COMPLEXITY:
 *
 * O(N)
 *
 * n = Number of timestamps for a particular key.
 * N = Total number of stored timestamp-value pairs.
 *
 */


package algorithm.searching;

import java.util.ArrayList;
import java.util.HashMap;



// ============================================================
// PAIR CLASS: STORES TIMESTAMP AND VALUE
// ============================================================

class Pair {

    int timestamp;
    String value;


    Pair(int timestamp, String value) {

        this.timestamp = timestamp;
        this.value = value;
    }
}



// ============================================================
// TIME MAP CLASS
// ============================================================

class TimeMap {


    // HashMap stores:
    //
    // Key   -> String
    // Value -> ArrayList of timestamp-value pairs.

    HashMap<String, ArrayList<Pair>> map = new HashMap<>();



    // SET METHOD
    // Time: O(1) amortized

    void set(String key, String value, int timestamp) {


        // Create a Pair containing timestamp and value.

        Pair pair = new Pair(timestamp, value);


        // If key exists:
        //     Get its existing ArrayList.
        //
        // If key does not exist:
        //     Create a new ArrayList and store it.
        //
        // Finally, add the Pair to the ArrayList.

        map.computeIfAbsent(key, k -> new ArrayList<>()).add(pair);
    }



    // GET METHOD
    // APPROACH: BINARY SEARCH
    // Time: O(log n)

    String get(String key, int timestamp) {


        // Check whether the key exists.

        if (!map.containsKey(key)) {

            return "";
        }


        // Get the ArrayList associated with the key.

        ArrayList<Pair> list = map.get(key);


        // Define Binary Search boundaries.

        int left = 0;
        int right = list.size() - 1;


        // Apply Binary Search.

        while (left <= right) {


            // Calculate the middle index.

            int mid = left + (right - left) / 2;


            // Find the rightmost timestamp
            // that is less than or equal to target.
            //
            // BINARY SEARCH PATTERN: UPPER BOUND - 1

            if (list.get(mid).timestamp <= timestamp) {


                // Current timestamp is valid.
                // Search for a larger valid timestamp.

                left = mid + 1;
            }

            else {


                // Current timestamp is greater than target.
                // Search in the left half.

                right = mid - 1;
            }
        }


        // If right becomes -1:
        // No timestamp is less than or equal to target.

        if (right == -1) {

            return "";
        }


        // right represents the largest index
        // whose timestamp is <= requested timestamp.

        return list.get(right).value;
    }
}



public class TimeBased_Key_ValueStore {


    public static void main(String[] args) {


        TimeMap timeMap = new TimeMap();


        // Insert values.

        timeMap.set("love", "high", 1);
        timeMap.set("love", "low", 4);
        timeMap.set("love", "mid", 10);
        timeMap.set("love", "very-low", 15);


        // Insert values for another key.

        timeMap.set("coding", "java", 5);
        timeMap.set("coding", "python", 8);



        // ====================================================
        // TEST CASES
        // ====================================================


        System.out.println("TIME BASED KEY-VALUE STORE");

        System.out.println();


        // Exact timestamp.

        System.out.println("get(love, 10): "
                + timeMap.get("love", 10));
        // Expected: mid


        // Timestamp between two stored timestamps.

        System.out.println("get(love, 12): "
                + timeMap.get("love", 12));
        // Expected: mid


        // Timestamp before the first timestamp.

        System.out.println("get(love, 0): "
                + timeMap.get("love", 0));
        // Expected: ""


        // Timestamp after the last timestamp.

        System.out.println("get(love, 20): "
                + timeMap.get("love", 20));
        // Expected: very-low


        // Another key.

        System.out.println("get(coding, 6): "
                + timeMap.get("coding", 6));
        // Expected: java


        // Nonexistent key.

        System.out.println("get(unknown, 10): "
                + timeMap.get("unknown", 10));
        // Expected: ""


        // Exact timestamp at the first position.

        System.out.println("get(love, 1): "
                + timeMap.get("love", 1));
        // Expected: high



        // ====================================================
        // COMPLEXITY
        // ====================================================

        System.out.println();

        System.out.println("Time Complexity:");

        System.out.println("set(): O(1) amortized");

        System.out.println("get(): O(log n)");

        System.out.println();

        System.out.println("Space Complexity: O(N)");
    }
}
