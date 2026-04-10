
class NumericFunctions<T extends Number> {

    private T num;

    
    public NumericFunctions(T num) {
        this.num = num;
    }


    public double reciprocal() {
        return 1.0 / num.doubleValue();
    }


    public double fractionalPart() {
        double value = num.doubleValue();
        return value - Math.floor(value);
    }


    public boolean absEqual(NumericFunctions<?> other) {
        return Math.abs(this.num.doubleValue()) == Math.abs(other.num.doubleValue());
    }
}