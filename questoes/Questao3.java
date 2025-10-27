package questoes;

// Questão 3 - Herança
// Demonstrar herança entre as classes

class Aluno3 extends Pessoa {
    private String matricula;
    private String curso;
    
    // Construtor
    public Aluno3(String nome, String matricula, String curso) {
        super(nome);
        this.matricula = matricula;
        this.curso = curso;
    }
    
    // Getters
    public String getMatricula() {
        return matricula;
    }
    
    public String getCurso() {
        return curso;
    }
}

class Professor extends Pessoa {
    private String disciplina;
    
    // Construtor
    public Professor(String nome, String disciplina) {
        super(nome);
        this.disciplina = disciplina;
    }
    
    // Getter
    public String getDisciplina() {
        return disciplina;
    }
}

public class Questao3 {
    public static void main(String[] args) {
        System.out.println("=== QUESTÃO 3: Herança ===");
        
        // Criando objeto Aluno com meus dados
        Aluno3 aluno = new Aluno3("Kaio Cérza", "25254411-5", 
                               "Análise e Desenvolvimento de Sistemas");
        
        // Criando objeto Professor
        Professor professor = new Professor("Dr. Carlos Oliveira", 
                                         "Programação Orientada a Objetos");
        
        // Exibindo dados
        System.out.println("\nDados do Aluno:");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Curso: " + aluno.getCurso());
        
        System.out.println("\nDados do Professor:");
        System.out.println("Nome: " + professor.getNome());
        System.out.println("Disciplina: " + professor.getDisciplina());
    }
}