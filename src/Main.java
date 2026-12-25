import java.util.OptionalInt;

public class Main {

    static OptionalInt secondLargest(int[] nums) {
        Integer largest = null;
        Integer second = null;

        for (int num : nums) {
            if (largest == null || num > largest) {
                second = largest;
                largest = num;
            } else if (num < largest && (second == null || num > second)) {
                second = num;
            }
        }

        return second == null ? OptionalInt.empty() : OptionalInt.of(second);
    }

    public static void main(String[] args) {
        int[] nums = {10, 5, 10, 8};
        OptionalInt result = secondLargest(nums);

        if (result.isPresent()) {
            System.out.println("Second largest element: " + result.getAsInt());
        } else {
            System.out.println("The array has fewer than two distinct values.");
        }
    }
}