public class TestNumeric {
    public static void main(String[] args) {

        NumericFunctions<Double> num1 = new NumericFunctions<>(9.76);
        NumericFunctions<Float> num2 = new NumericFunctions<>(-9.76f);

        System.out.println("Reciprocal: " + num1.reciprocal());
        System.out.println("Fractional Part: " + num1.fractionalPart());

        System.out.println("Absolute values equal: " + num1.absEqual(num2));
    }
}