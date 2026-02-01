package utils;

public class ReflectionUtils {
    public static void inspect(Object o) {
        Class<?> c = o.getClass();
        System.out.println("Class: " + c.getName());
        for (var f : c.getDeclaredFields())
            System.out.println("Field: " + f.getName());
    }
}
