package src.introducao;


public class Pessoa {

   
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }
    //getter
    public String getNome(){ return nome; }

    //setter
    public void setNome(String nome){ this.nome = nome;}

    public void fazerAniversario(){
        this.idade +=1 ;
    }
    public String toString(){
        return nome + " ( " + idade + " anos)";
    }

}

