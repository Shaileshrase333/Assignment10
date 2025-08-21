package Assignment10;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortIntegersDesc {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 5, 25, 15, 1);

        Collections.sort(nums, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                return b - a;
            }
        });

        System.out.println(nums);
    }
}
