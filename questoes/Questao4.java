package questoes;

// Questão 4 - Polimorfismo
// Demonstrar polimorfismo com o método apresentar()

class Aluno4 extends Pessoa {
    private String matricula;
    private String curso;
    
    public Aluno4(String nome, String matricula, String curso) {
        super(nome);
        this.matricula = matricula;
        this.curso = curso;
    }
    
    @Override
    public String apresentar() {
        return "Olá, sou o aluno " + getNome() + 
               ", matrícula " + matricula + 
               ", do curso de " + curso;
    }
}

class Professor4 extends Pessoa {
    private String disciplina;
    
    public Professor4(String nome, String disciplina) {
        super(nome);
        this.disciplina = disciplina;
    }
    
    @Override
    public String apresentar() {
        return "Olá, sou o professor " + getNome() + 
               ", leciono " + disciplina;
    }
}

public class Questao4 {
    public static void main(String[] args) {
        System.out.println("=== QUESTÃO 4: Polimorfismo ===");
        
        // Criando objetos
        Aluno4 aluno = new Aluno4("Kaio Cérza", "25254411-5", 
                               "Análise e Desenvolvimento de Sistemas");
        Professor4 professor = new Professor4("Dr. Carlos Oliveira", 
                                          "Programação Orientada a Objetos");
        
        // Demonstrando polimorfismo
        System.out.println("\nApresentações usando polimorfismo:");
        System.out.println(aluno.apresentar());
        System.out.println(professor.apresentar());
    }
}