import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Practice {


    public static void main(String[] args) {
        System.out.println("my systrem");

        //How do you remove duplicate elements from a list using Java 8 streams?
        List<Integer> list = Arrays.asList(1,2,3,1,3,1,3,1,45,8);
       List<Integer>result =  list.stream().distinct().collect(Collectors.toList());
        System.out.println(result);

        //3) How do you find frequency of each character in a string using Java 8 streams?



    }
}
