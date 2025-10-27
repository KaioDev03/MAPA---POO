package questoes;

// Questão 5 - Interface
// Demonstrar uso de interface

class Aluno5 extends Pessoa implements Avaliado {
    private String matricula;
    private String curso;
    
    public Aluno5(String nome, String matricula, String curso) {
        super(nome);
        this.matricula = matricula;
        this.curso = curso;
    }
    
    @Override
    public String avaliarDesempenho() {
        return "Aluno " + getNome() + " obteve ótimo desempenho!";
    }
}

public class Questao5 {
    public static void main(String[] args) {
        System.out.println("=== QUESTÃO 5: Interface ===");
        
        // Criando objeto Aluno
        Aluno5 aluno = new Aluno5("Kaio Cérza", "25254411-5", 
                               "Análise e Desenvolvimento de Sistemas");
        
        // Demonstrando uso da interface
        System.out.println("\nAvaliação de desempenho:");
        System.out.println(aluno.avaliarDesempenho());
    }
}