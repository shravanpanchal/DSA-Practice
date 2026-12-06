
package stack;

import java.util.ArrayList;

public class MinStack {

    // ============================================================
    // APPROACH 1: STACK (PAIR / ARRAYLIST)
    //
    // Store each element along with the minimum element so far.
    //
    // Time: O(1) for all operations
    // Space: O(n)
    // ============================================================

    static class MinStackPair {

        static class Pair {
            Integer val;
            Integer min;

            Pair(Integer val, Integer min) {
                this.val = val;
                this.min = min;
            }
        }

        ArrayList<Pair> items;

        MinStackPair() {
            items = new ArrayList<>();
        }

        public void push(Integer val) {
            int min = items.isEmpty()
                    ? val
                    : Math.min(val, items.get(items.size() - 1).min);

            items.add(new Pair(val, min));
        }

        public Integer pop() {
            if (items.isEmpty()) return null;
            return items.remove(items.size() - 1).val;
        }

        public Integer top() {
            if (items.isEmpty()) return null;
            return items.get(items.size() - 1).val;
        }

        public Integer getMin() {
            if (items.isEmpty()) return null;
            return items.get(items.size() - 1).min;
        }
    }


    // ============================================================
    // APPROACH 2: TWO STACKS (ARRAYLIST)
    //
    // items    : Stores actual elements.
    // minValue : Stores minimum element at each index.
    //
    // Time: O(1) for all operations
    // Space: O(n)
    // ============================================================

    static class TwoStackMinStack {

        ArrayList<Integer> items;
        ArrayList<Integer> minValue;

        TwoStackMinStack() {
            items = new ArrayList<>();
            minValue = new ArrayList<>();
        }

        public void push(Integer val) {
            items.add(val);

            minValue.add(
                minValue.isEmpty()
                    ? val
                    : Math.min(val, minValue.get(minValue.size() - 1))
            );
        }

        public Integer pop() {
            if (items.isEmpty()) return null;

            minValue.remove(minValue.size() - 1);
            return items.remove(items.size() - 1);
        }

        public Integer top() {
            if (items.isEmpty()) return null;
            return items.get(items.size() - 1);
        }

        public Integer getMin() {
            if (minValue.isEmpty()) return null;
            return minValue.get(minValue.size() - 1);
        }
    }


    // ============================================================
    // APPROACH 3: MATHEMATICAL ENCODING (SINGLE STACK)
    //
    // Store encoded values whenever a new minimum is encountered.
    //
    // Encoded Value = 2 * val - min
    //
    // Previous Minimum = 2 * min - encodedValue
    //
    // Time: O(1) for all operations
    // Space: O(n)
    //
    // long is used to prevent integer overflow.
    // ============================================================

    static class MinStackMathApproach {

        ArrayList<Long> items;
        Long min;

        MinStackMathApproach() {
            items = new ArrayList<>();
        }

        public void push(Integer val) {

            if (items.isEmpty()) {
                min = (long) val;
                items.add((long) val);
            }
            else {

                if (val < min) {
                    items.add(2L * val - min);
                    min = (long) val;
                }
                else {
                    items.add((long) val);
                }
            }
        }

        public Integer pop() {

            if (items.isEmpty()) return null;

            long value = items.remove(items.size() - 1);

            if (value < min) {

                int poppedValue = min.intValue();

                // Restore previous minimum.
                min = 2 * min - value;

                if (items.isEmpty()) {
                    min = null;
                }

                return poppedValue;
            }

            return (int) value;
        }

        public Integer top() {

            if (items.isEmpty()) return null;

            long value = items.get(items.size() - 1);

            if (value < min) {
                return min.intValue();
            }

            return (int) value;
        }

        public Integer getMin() {
            if (items.isEmpty()) return null;
            return min.intValue();
        }
    }

    
    

    // ============================================================
    // MAIN METHOD
    // ============================================================

    public static void main(String[] args) {

        // --------------------------------------------------------
        // APPROACH 1: STACK (PAIR / ARRAYLIST)
        // --------------------------------------------------------

        MinStackPair st = new MinStackPair();

        System.out.println("APPROACH 1: STACK (PAIR / ARRAYLIST)");
        System.out.println("Time Complexity : O(1)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("\n--- Push Operations ---");

        st.push(5);
        st.push(3);
        st.push(7);
        st.push(2);

        System.out.println("Minimum Element : " + st.getMin());
        System.out.println("Top Element     : " + st.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + st.pop());
        System.out.println("Top Element     : " + st.top());
        System.out.println("Minimum Element : " + st.getMin());

        System.out.println("\nPopped Element  : " + st.pop());
        System.out.println("Top Element     : " + st.top());
        System.out.println("Minimum Element : " + st.getMin());


        // --------------------------------------------------------
        // APPROACH 2: TWO STACKS (ARRAYLIST)
        // --------------------------------------------------------

        TwoStackMinStack sta = new TwoStackMinStack();

        System.out.println("\n\nAPPROACH 2: TWO STACKS (ARRAYLIST)");
        System.out.println("Time Complexity : O(1)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("\n--- Push Operations ---");

        sta.push(5);
        sta.push(3);
        sta.push(7);
        sta.push(2);

        System.out.println("Minimum Element : " + sta.getMin());
        System.out.println("Top Element     : " + sta.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + sta.pop());
        System.out.println("Top Element     : " + sta.top());
        System.out.println("Minimum Element : " + sta.getMin());

        System.out.println("\n--- More Pop Operations ---");

        System.out.println("Popped Element  : " + sta.pop());
        System.out.println("Top Element     : " + sta.top());
        System.out.println("Minimum Element : " + sta.getMin());


        // --------------------------------------------------------
        // APPROACH 3: MATHEMATICAL ENCODING (SINGLE STACK)
        // --------------------------------------------------------

        MinStackMathApproach math = new MinStackMathApproach();

        System.out.println("\n\nAPPROACH 3: MATHEMATICAL ENCODING");
        System.out.println("Time Complexity : O(1)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("\n--- Push Operations ---");

        math.push(5);
        math.push(3);
        math.push(7);
        math.push(2);

        System.out.println("Minimum Element : " + math.getMin());
        System.out.println("Top Element     : " + math.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + math.pop());
        System.out.println("Top Element     : " + math.top());
        System.out.println("Minimum Element : " + math.getMin());

        System.out.println("\n--- More Pop Operations ---");

        System.out.println("Popped Element  : " + math.pop());
        System.out.println("Top Element     : " + math.top());
        System.out.println("Minimum Element : " + math.getMin());
    }
}
