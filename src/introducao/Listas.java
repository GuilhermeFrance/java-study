package introducao;

import java.util.*;

public class Listas {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        nomes.add("João");
        nomes.add("Maria");

        System.out.println(nomes);

        //para remover o primeiro item do array
        nomes.remove(0);
         System.out.println(nomes);
        nomes.add("Cléber");
        nomes.add("Ricardo");
        System.out.println("O tamanho da lista de nomes é " + nomes.size() + ": " +nomes);
    }
}
