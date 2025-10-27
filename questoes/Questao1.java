package questoes;

// Questão 1 - Classe e Objeto
// Criar uma classe Aluno com os atributos nome e matrícula
// No método main, criar um objeto Aluno com seus próprios dados

class Aluno {
    // Atributos da classe
    String nome;
    String matricula;
    
    // Construtor para inicializar os atributos
    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }
}

public class Questao1 {
    public static void main(String[] args) {
        // Criando um objeto Aluno com meus dados pessoais
        Aluno aluno = new Aluno("Kaio Cérza", "25254411-5");
        
        // Exibindo os dados do aluno no console
        System.out.println("=== QUESTÃO 1: Classe e Objeto ===");
        System.out.println("Nome: " + aluno.nome);
        System.out.println("Matrícula: " + aluno.matricula);
    }
}