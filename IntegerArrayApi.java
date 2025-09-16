import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;


/**
 * IntegerArrayAPI, took about an hour to complete
 */
public class IntegerArrayApi {

    public static void main(String[] args) {

        //problem 3 tests
        System.out.println("\n=== Problem 3: Integer array API ===\n");
        int[] A = new int[] {-100, 13, 5, 0, 5, 7, 10000, 0, -7, -24, 2456, 8, 4, 2456, 100, -100, 0};
        System.out.println("Original array: " + Arrays.toString(A));
        IntegerArrayApi integerArrayApi = new IntegerArrayApi(A);
        System.out.println("Which distinct integers are present in A: " + integerArrayApi.getDistinctIntegers());
        System.out.println("How many times does 5 appear in A: " + integerArrayApi.getCount(5));
        System.out.println("How many times does 1 appear in A: " + integerArrayApi.getCount(1));
        System.out.println("How many negatives (<0) are in the array: " + integerArrayApi.getNegativeCount());
        System.out.println("How many positives (>0) are in the array: " + integerArrayApi.getPositiveCount());
        System.out.println("How many zeros: " + integerArrayApi.getCount(0));
        System.out.println("Get the whole thing: " + integerArrayApi.getAllIntegersWithCounts());
    }


    //lets keep it for record sake
    private int[] originalArray;
    private Map<Integer, Integer> everything;
    private int numberOfpositives = 0;
    private int numberOfnegatives = 0;

    public IntegerArrayApi(int[] A) {
        originalArray = A;
        init(originalArray);
    }

    private void init(int[] a) {
        everything = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            if (a[i] < 0) {
                numberOfnegatives++;
            } else if (a[i] > 0) {
                numberOfpositives++;
            }
            add(everything, a[i]);
        }
    }
    private void add(Map<Integer, Integer> map, int value) {
        Integer currentCount = map.get(value);
        map.put(value, (currentCount != null)?currentCount + 1 : 1);
    }

    /**
     * Which distinct integers are present in A?
     * @return distinct integers in A
     */
    public Set<Integer> getDistinctIntegers() {
        return everything.keySet();
    }

    /**
     * Given an integer, how many times does it appear in A?
     * @param value
     * @return number of how many times value appears in A
     */
    public Integer getCount(int value) {
        return everything.getOrDefault(value, 0);
    }

    /**
     * How many negatives (<0) are in the array?
     * @return number of negatives (<0) in the array
     */
    public Integer getNegativeCount() {
        return numberOfnegatives;
    }

    /**
     * How many positives (>0) are in the array?
     * @return number of positives (>0) in the array
     */
    public Integer getPositiveCount() { return numberOfpositives; }

    /**
     * In case they want to do it all by themselves.
     * @return map of all integers from original array with correspondent occurrences
     */
    public Map<Integer, Integer> getAllIntegersWithCounts() {
        return everything;
    }
}
