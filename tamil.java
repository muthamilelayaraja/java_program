
import java.util.*;

public class tamil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Second Largest Element
        int[] a = {10, 20, 5, 40, 30};
        int max = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > max) {
                second = max;
                max = x;
            } else if (x > second && x != max) {
                second = x;
            }
        }
        System.out.println("1. Second Largest: " + second);

        // 2. Reverse a String
        String s = "Programming";
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--)
            rev += s.charAt(i);
        System.out.println("2. Reverse String: " + rev);

        // 3. Palindrome Number
        int num = 121, temp = num, reverse = 0;
        while (temp > 0) {
            reverse = reverse * 10 + temp % 10;
            temp /= 10;
        }
        System.out.println("3. Palindrome: " + (num == reverse));

        // 4. Armstrong Number
        int n = 153, t = n, sum = 0;
        while (t > 0) {
            int d = t % 10;
            sum += d * d * d;
            t /= 10;
        }
        System.out.println("4. Armstrong: " + (n == sum));

        // 5. Prime Numbers
        System.out.print("5. Prime Numbers: ");
        for (int i = 2; i <= 50; i++) {
            boolean prime = true;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) System.out.print(i + " ");
        }
        System.out.println();

        // 6. Fibonacci Series
        int x = 0, y = 1;
        System.out.print("6. Fibonacci: ");
        for (int i = 1; i <= 10; i++) {
            System.out.print(x + " ");
            int z = x + y;
            x = y;
            y = z;
        }
        System.out.println();

        // 7. Factorial
        int factNum = 5;
        long fact = 1;
        for (int i = 1; i <= factNum; i++)
            fact *= i;
        System.out.println("7. Factorial: " + fact);

        // 8. Count Vowels
        String word = "education";
        int vowels = 0;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if ("aeiouAEIOU".indexOf(c) != -1)
                vowels++;
        }
        System.out.println("8. Vowels: " + vowels);

        // 9. Anagram Check
        String s1 = "listen", s2 = "silent";
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
        System.out.println("9. Anagram: " + Arrays.equals(c1, c2));

        // 10. Remove Duplicates
        int[] arr = {1, 2, 2, 3, 4, 4, 5};
        System.out.print("10. Unique Elements: ");
        for (int i = 0; i < arr.length; i++) {
            boolean duplicate = false;
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) duplicate = true;
            }
            if (!duplicate) System.out.print(arr[i] + " ");
        }
        System.out.println();

        // 11. Sum of Array Elements
        int[] nums = {10, 20, 30, 40, 50};
        int total = 0;
        for (int v : nums) total += v;
        System.out.println("11. Array Sum: " + total);

        // 12. Find Missing Number
        int[] numbers = {1, 2, 3, 5, 6};
        int expected = 6 * 7 / 2;
        int actual = 0;
        for (int v : numbers) actual += v;
        System.out.println("12. Missing Number: " + (expected - actual));

        // 13. Character Frequency
        String text = "banana";
        System.out.print("13. Character Frequency: ");
        for (int i = 0; i < text.length(); i++) {
            boolean seen = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j))
                    seen = true;
            }
            if (!seen) {
                int count = 0;
                for (int j = 0; j < text.length(); j++) {
                    if (text.charAt(i) == text.charAt(j))
                        count++;
                }
                System.out.print(text.charAt(i) + "=" + count + " ");
            }
        }
        System.out.println();

        // 14. Linear Search
        int[] searchArr = {5, 10, 15, 20, 25};
        int key = 20, position = -1;
        for (int i = 0; i < searchArr.length; i++) {
            if (searchArr[i] == key) {
                position = i;
                break;
            }
        }
        System.out.println("14. Search Position: " + position);

        // 15. Binary Search
        int[] sorted = {10, 20, 30, 40, 50};
        int target = 30, low = 0, high = sorted.length - 1;
        int found = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (sorted[mid] == target) {
                found = mid;
                break;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("15. Binary Search Index: " + found);

        // 16. Bubble Sort
        int[] b = {5, 2, 8, 1, 3};
        for (int i = 0; i < b.length - 1; i++) {
            for (int j = 0; j < b.length - i - 1; j++) {
                if (b[j] > b[j + 1]) {
                    int tempValue = b[j];
                    b[j] = b[j + 1];
                    b[j + 1] = tempValue;
                }
            }
        }
        System.out.println("16. Bubble Sort: " + Arrays.toString(b));

        // 17. GCD
        int num1 = 24, num2 = 36;
        while (num2 != 0) {
            int r = num1 % num2;
            num1 = num2;
            num2 = r;
        }
        System.out.println("17. GCD: " + num1);

        // 18. Perfect Number
        int perfect = 28, divisorSum = 0;
        for (int i = 1; i <= perfect / 2; i++) {
            if (perfect % i == 0) divisorSum += i;
        }
        System.out.println("18. Perfect Number: " + (perfect == divisorSum));

        // 19. Matrix Addition
        int[][] m1 = {{1, 2}, {3, 4}};
        int[][] m2 = {{5, 6}, {7, 8}};
        System.out.println("19. Matrix Addition:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print((m1[i][j] + m2[i][j]) + " ");
            }
            System.out.println();
        }

        // 20. Find Maximum Subarray Sum
        int[] sub = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int current = sub[0], best = sub[0];
        for (int i = 1; i < sub.length; i++) {
            current = Math.max(sub[i], current + sub[i]);
            best = Math.max(best, current);
        }
        System.out.println("20. Maximum Subarray Sum: " + best);

        sc.close();
    }
}
