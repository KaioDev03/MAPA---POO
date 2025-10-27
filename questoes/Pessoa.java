package questoes;

public class Pessoa {
    private String nome;
    
    // Construtor
    public Pessoa(String nome) {
        this.nome = nome;
    }
    
    // Getter
    public String getNome() {
        return nome;
    }
    
    // Setter
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    // Método para ser sobrescrito nas classes filhas
    public String apresentar() {
        return "Olá, meu nome é " + nome;
    }
}