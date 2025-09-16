import java.math.BigDecimal;

public class CompareTwoDouble {

    public static void main(String[] args) {

        //problem 1 tests
        System.out.println("\n=== Problem 1: Method that compares 2 doubles ===\n");
        CompareTwoDouble compareTwoDouble = new CompareTwoDouble();
        System.out.println("15.35 and 15.35 are equal: " + compareTwoDouble.equal(15.35, 15.35));
        System.out.println("15.35 and 15.3511 are equal: " + compareTwoDouble.equal(15.35, 15.3511));
        System.out.println("15.35 and 18.35 are equal: " + compareTwoDouble.equal(15.35, 18.35));
        System.out.println("0 and 0 are equal: " + compareTwoDouble.equal(0.00, 0.00));
        System.out.println("+0 and -0 are equal: " + compareTwoDouble.equal(0.00, -0.00));
        System.out.println("Math.sqrt(3.0) and 3.0 / Math.sqrt(3.0) are equal: " + compareTwoDouble.equal(Math.sqrt(3.0), (3.0 / Math.sqrt(3.0))));

        System.out.println("\n=== Problem 1: Method that compares 2 doubles with more precision ===\n");
        System.out.println("15.35 and 15.35 are equal: " + compareTwoDouble.equalOne(15.35, 15.35));
        System.out.println("15.35 and 15.3511 are equal: " + compareTwoDouble.equalOne(15.35, 15.3511));
        System.out.println("15.35 and 18.35 are equal: " + compareTwoDouble.equalOne(15.35, 18.35));
        System.out.println("0 and 0 are equal: " + compareTwoDouble.equalOne(0.00, 0.00));
        System.out.println("+0 and -0 are equal: " + compareTwoDouble.equalOne(0.00, -0.00));
        System.out.println("Math.sqrt(3.0) and 3.0 / Math.sqrt(3.0) are equal: " + compareTwoDouble.equalOne(Math.sqrt(3.0), (3.0 / Math.sqrt(3.0))));

        System.out.println("\n=== Problem 1: Method that compares 2 doubles with precision defined ===\n");
        System.out.println("15.35 and 15.35 are equal: " + compareTwoDouble.equalWithScaleDefined(15.35, 15.35, 4));
        System.out.println("15.35 and 15.3511 are equal: " + compareTwoDouble.equalWithScaleDefined(15.35, 15.3511, 4));
        System.out.println("15.35 and 18.35 are equal: " + compareTwoDouble.equalWithScaleDefined(15.35, 18.35, 4));
        System.out.println("0 and 0 are equal: " + compareTwoDouble.equalWithScaleDefined(0.00, 0.00, 4));
        System.out.println("+0 and -0 are equal: " + compareTwoDouble.equalWithScaleDefined(0.00, -0.00, 4));

        System.out.println("Math.sqrt(3.0) and 3.0 / Math.sqrt(3.0) are equal, scale 4: " + compareTwoDouble.equalWithScaleDefined(Math.sqrt(3.0), (3.0 / Math.sqrt(3.0)), 4));
        System.out.println("Math.sqrt(3.0) and 3.0 / Math.sqrt(3.0) are equal, scale 24: " + compareTwoDouble.equalWithScaleDefined(Math.sqrt(3.0), (3.0 / Math.sqrt(3.0)), 24));
    }


    /**
     * Solution method for problem 1, took 30 min to finalize.
     * Since arguments are primitive NaN is not considered.
     * @param one double primitive
     * @param two double primitive
     * @return whether or not two arguments are equal
     */
    public boolean equal(double one, double two) {
        return BigDecimal.valueOf(one).compareTo(BigDecimal.valueOf(two)) == 0;
    }


    /**
     * Comparison of two double with scale 15.
     * in this case Math.sqrt(3.0) and 3.0 / Math.sqrt(3.0) are equal.
     * because
     * Math.sqrt(3.0) = 1.7320508075688772
     * 3.0 / Math.sqrt(3.0) =  1.7320508075688774
     * and the difference is only in 16th digit.
     *
     * @param one
     * @param two
     * @return
     */
    public boolean equalOne(double one, double two) {
        double delta = 0.000000000000001d;
        return Math.abs(one - two) < delta;
    }

    /**
     * Comparison of two double with scale that we want
     * in which case whether or not Math.sqrt(3.0) and 3.0 / Math.sqrt(3.0) are equal depends.
     *
     * @param one
     * @param two
     * @return
     */
    public boolean equalWithScaleDefined(double one, double two, int scale) {
        BigDecimal oneD = BigDecimal.valueOf(one).setScale(scale, BigDecimal.ROUND_HALF_UP);
        BigDecimal twoD = BigDecimal.valueOf(two).setScale(scale, BigDecimal.ROUND_HALF_UP);
        return oneD.compareTo(twoD) == 0;
    }
}
