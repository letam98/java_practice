package StreamString;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FirstRepeated {
    public static void main(String[] args) {
        String name="ketan kanoje";
        Set<String> ch=new HashSet<>();
      String res =  Arrays.stream(name.split(""))
                .filter(data -> !ch.add(data))
              .findFirst()
              .get();

        System.out.println(res);
    }
}
