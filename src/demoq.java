import java.util.Arrays;
import java.util.List;

public class demoq {
        public static void main(String[] args) {
            List<String> list = Arrays.asList("apple", "banaNa","swqr");

            double count = list.stream().mapToInt(String::length).average().orElse(0);
            System.out.println(count);
        }
    }

