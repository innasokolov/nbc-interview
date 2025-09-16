import java.math.BigDecimal;
import java.util.Arrays;

public class Algorithm {

    public static void main(String[] args) {

        //problem 4 tests
        System.out.println("\n=== Problem 4: Algorithm ===\n");
        int[] zerosAndThrees = new int[100000000];
        for (int i = 0; i < 99999999; i+=2) {
            zerosAndThrees[i] = 0;
            zerosAndThrees[i + 1] = 3;
        }
        Algorithm algorithm = new Algorithm();
        Long begin = System.currentTimeMillis();
        long result = algorithm.numberOfThreesOne(zerosAndThrees);
        System.out.println("\nAlgorithm time elapsed one: " + ( System.currentTimeMillis() - begin) + ": " + result);
        begin = System.currentTimeMillis();
        result = algorithm.numberOfThreesTwo(zerosAndThrees);
        System.out.println("Algorithm time elapsed two: " + ( System.currentTimeMillis() - begin) + ": " + result);
        begin = System.currentTimeMillis();
        result = algorithm.numberOfThreesThree(zerosAndThrees);
        System.out.println("Algorithm time elapsed three: " + ( System.currentTimeMillis() - begin) + ": " + result);
        begin = System.currentTimeMillis();
        result = algorithm.numberOfThreesFour(zerosAndThrees);
        System.out.println("Algorithm time elapsed four: " + ( System.currentTimeMillis() - begin) + ": " + result);
        begin = System.currentTimeMillis();
        result = algorithm.numberOfThreesFive(zerosAndThrees);
        System.out.println("Algorithm time elapsed five: " + ( System.currentTimeMillis() - begin) + ": " + result);
    }

    /**
     * Straight forward, single array run
     * @param array
     * @return
     */
    public long numberOfThreesOne(int[] array) {
        long count = 0l;
        for (int next : array) {
            if(next == 3) {
                count+=1;
            }
        }
        return count;
    }

    /**
     * Straight forward, single array run,
     * marginally better performance because array calls are explicit.
     * @param array
     * @return
     */
    public long numberOfThreesTwo(int[] array) {
        long count = 0l;
        for (int i = 0; i < array.length; i++) {
            if(array[i] == 3) {
                count+=1;
            }
        }
        return count;
    }

    /**
     * Sorting does not help, it creates multiple array runs.
     * Performance degradation.
     * @param array
     * @return
     */
    public long numberOfThreesThree(int[] array) {
        Arrays.sort(array);
        int i = 0;
        while (array[i] == 0) {
            i++;
        }
        return array.length - i ;
    }

    /**
     * Performance degradation.
     *
     * @param array
     * @return
     */
    public long numberOfThreesFour(int[] array) {
        Arrays.sort(array);
        return numberOfThrees(array);
    }

    private long numberOfThrees(int[] array) {
        if (array.length == 0) {
            return 0;
        }
        int index = array.length / 2;
        int middle = array[index];
        if (middle == 3) {
            return array.length - index + numberOfThrees(Arrays.copyOfRange(array, 0, index - 1));
        } else {
            return numberOfThrees(Arrays.copyOfRange(array, index, array.length - 1));
        }
    }

    /**
     * Sum it up avaiding comparison
     * @param array
     * @return
     */
    public long numberOfThreesFive(int[] array) {
        long sum = 0l;
        for (int next : array) {
            sum+=next;
        }
        return sum / 3;
    }
}
