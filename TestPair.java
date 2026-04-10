public class TestPair {
    public static void main(String[] args) {

        Pair<String, Integer> student = new Pair<>("Ismayil", 90);

        System.out.println("Key: " + student.getKey());
        System.out.println("Value: " + student.getValue());

        student.setValue(95);
        System.out.println("Updated Pair: " + student);
    }
}