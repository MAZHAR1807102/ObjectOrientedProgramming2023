import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional; // Used for handling values that might be null (like max/min)
import java.util.stream.Collectors;

public class LabdaCalculusMore {

    public static void main(String[] args) {
        try {
            // Original list
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

            // New list with duplicates to demonstrate 'distinct'
            List<Integer> duplicateList = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);

            System.out.println("Original List: " + numbers);
            System.out.println("Duplicate List: " + duplicateList);
            System.out.println("------------------------------------------------");

            // 1. Filter out all even numbers
            List<Integer> oddNumbers = numbers.stream()
                    .filter(n -> n % 2 != 0)
                    .collect(Collectors.toList());
            System.out.println("1. Filtered (Odds only): " + oddNumbers);

            // 2. Map to Squares
            List<Integer> squares = numbers.stream()
                    .map(n -> n * n)
                    .collect(Collectors.toList());
            System.out.println("2. Squares: " + squares);

            // 3. Reduce to Sum
            int sum = numbers.stream()
                    .reduce(0, (a, b) -> a + b);
            System.out.println("3. Sum of all numbers: " + sum);

            // 4. Sort in Descending Order
            List<Integer> sortedDesc = numbers.stream()
                    .sorted((a, b) -> b - a)
                    .collect(Collectors.toList());
            System.out.println("4. Sorted Descending: " + sortedDesc);

            // 5. Print Each Element
            System.out.print("5. Printing each element: ");
            numbers.forEach(n -> System.out.print(n + " "));
            System.out.println();

            // --- NEW LAMBDA OPERATIONS BELOW ---

            // 6. Distinct (Remove Duplicates)
            // Logic: Looks at duplicateList and keeps only unique numbers
            List<Integer> uniqueNumbers = duplicateList.stream()
                    .distinct()
                    .collect(Collectors.toList());
            System.out.println("6. Distinct (No Duplicates): " + uniqueNumbers);

            // 7. Max (Find the largest number)
            // Logic: Compares two numbers (a, b) and keeps the larger one.
            // We use 'Optional' because the list could theoretically be empty.
            Optional<Integer> maxVal = numbers.stream()
                    .max((a, b) -> a.compareTo(b));

            // We verify if a value is present before getting it
            if (maxVal.isPresent()) {
                System.out.println("7. Max Value: " + maxVal.get());
            }

            // 8. AnyMatch (Is there a number greater than 8?)
            // Logic: Returns true immediately if ONE number matches the rule.
            boolean hasBigNumber = numbers.stream()
                    .anyMatch(n -> n > 8);
            System.out.println("8. Is there any number > 8? " + hasBigNumber);

            // 9. AllMatch (Are ALL numbers positive?)
            // Logic: Returns true only if EVERY number matches the rule.
            boolean allPositive = numbers.stream()
                    .allMatch(n -> n > 0);
            System.out.println("9. Are all numbers positive? " + allPositive);

            // 10. Count (How many odd numbers are there?)
            // Logic: Filters first, then counts the remaining items.
            long oddCount = numbers.stream()
                    .filter(n -> n % 2 != 0)
                    .count();
            System.out.println("10. Count of odd numbers: " + oddCount);

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
