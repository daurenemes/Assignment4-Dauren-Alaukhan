package utils;

import java.util.Comparator;
import java.util.List;

public class SortingUtils {
    public static <T extends Comparable<T>> void sort(List<T> list) {
        list.sort(Comparator.naturalOrder());
    }
}
