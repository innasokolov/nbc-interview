
public class PositiveIntegersSum {


    public static void main(String[] args) {

        //problem 2 tests
        System.out.println("\n=== Problem 2: Method that sums up all integers ===\n");
        PositiveIntegersSum positiveIntegersSum = new PositiveIntegersSum();
        long begin = System.currentTimeMillis();
        positiveIntegersSum.get();
        System.out.println("\ntime elapsed: " + ( System.currentTimeMillis() - begin));
        begin = System.currentTimeMillis();
        positiveIntegersSum.getImproved();
        System.out.println("time elapsed improved: " + ( System.currentTimeMillis() - begin));
    }


    /**
     * Initial method implementation
     * for problem 2, came from NBC
     * @return sum of all integers
     */
    public Long get() {
        Long sum = 0l;
        for (int i = 1; i < Integer.MAX_VALUE; i++) {
            sum += i;
        }
        return sum;
    }

    /**
     * Improved method implementation, took 45 mins to finalize
     * for problem 2
     * @return sum of all integers
     */
    public Long getImproved() {
        long sum = 0l;  //improvement 1: change Long to primitive long which saves time on boxing up
        int max = Integer.MAX_VALUE; //improvement 2: pull in MAX value outside of the loop, marginal improvement
        for (int i = 1; i < max; i++) {
            sum += i;
        }
        return sum;
    }
}
