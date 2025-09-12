import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(1,2,2,2,3,3,4,4,5);

        Set<Integer> uniq= new HashSet<>();
        Set<Integer> dup=num.stream().filter(n-> !uniq.add(n)).collect(Collectors.toSet());
        System.out.println("Duplicates : "+dup);

    }
}