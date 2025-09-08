package introducao;

import java.util.*;

public class Mapp {
    public static void main(String[] args) {
        Map<String, Integer> idade = new HashMap<>();
        idade.put("João", 19);
        idade.put("Maria", 15);

        System.out.println(idade);
        System.out.println(idade.get("João"));

        System.out.println(idade.containsKey("João")); //true
        System.out.println(idade.containsValue(40)); //false
    }
}
