package questoes;

// Questão 2 - Encapsulamento
// Modificar a classe Aluno para que os atributos sejam privados
// Criar getters e setters para acessar e alterar os dados

class Aluno2 {
    // Atributos privados (encapsulamento)
    private String nome;
    private String matricula;
    
    // Construtor
    public Aluno2(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }
    
    // Getter para nome
    public String getNome() {
        return nome;
    }
    
    // Setter para nome
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    // Getter para matrícula
    public String getMatricula() {
        return matricula;
    }
    
    // Setter para matrícula
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}

public class Questao2 {
    public static void main(String[] args) {
        System.out.println("=== QUESTÃO 2: Encapsulamento ===");
        
        // Criando objeto Aluno
        Aluno2 aluno = new Aluno2("Kaio Cérza", "25254411-5");
        
        // Exibindo nome original usando getter
        System.out.println("Nome original: " + aluno.getNome());
        
        // Alterando o nome usando setter
        aluno.setNome("Kaio França");
        
        // Exibindo nome alterado usando getter
        System.out.println("Nome alterado: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
    }
}