package scanner;

import java.util.Scanner;

public class Leitor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Olá, digite o seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Olá, " + nome + ". Digite sua idade");
        int idade = sc.nextInt();
        if(idade>18){
            System.out.println("Certo " + nome + ", aqui está o seu saldo bancário.");
        }else { System.out.println("Desculpe " + nome + ", você é menor de idade."); }
    }
}
