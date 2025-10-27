# MAPA - Programação Orientada a Objetos
**Aluno:** Kaio Cérza de Almeida França  
**RA:** 25254411-5  
**Curso:** Análise e Desenvolvimento de Sistemas

## Estrutura do Projeto
O projeto está organizado em pacotes e arquivos separados para demonstrar cada conceito de POO:

```
questoes/
├── Avaliado.java     - Interface para demonstração
├── Pessoa.java       - Classe base do sistema
├── Questao1.java     - Demonstração de Classe e Objeto
├── Questao2.java     - Demonstração de Encapsulamento
├── Questao3.java     - Demonstração de Herança
├── Questao4.java     - Demonstração de Polimorfismo
└── Questao5.java     - Demonstração de Interface
```

## Detalhamento das Questões

### Questão 1 - Classe e Objeto
- **Objetivo:** Criar uma classe básica e instanciar objetos
- **Implementação:**
  - Criação da classe `Aluno` com atributos básicos (nome e matrícula)
  - Demonstração da criação de objeto com dados pessoais
  - Acesso direto aos atributos da classe
- **Conceitos aplicados:**
  - Definição de classe
  - Criação de atributos
  - Instanciação de objetos
  - Construtor

### Questão 2 - Encapsulamento
- **Objetivo:** Demonstrar o encapsulamento de dados
- **Implementação:**
  - Modificação da classe `Aluno` para usar atributos privados
  - Criação de getters e setters
  - Demonstração de modificação controlada de atributos
- **Conceitos aplicados:**
  - Modificadores de acesso (private)
  - Métodos getters e setters
  - Proteção de dados
  - Controle de acesso a atributos

### Questão 3 - Herança
- **Objetivo:** Demonstrar herança entre classes
- **Implementação:**
  - Criação da classe base `Pessoa`
  - Extensão da classe `Pessoa` em `Aluno` e `Professor`
  - Demonstração da herança de atributos e métodos
- **Conceitos aplicados:**
  - Herança de classe
  - Reuso de código
  - Especialização de classes
  - Palavra-chave `extends`
  - Construtor com `super()`

### Questão 4 - Polimorfismo
- **Objetivo:** Demonstrar polimorfismo com método apresentar()
- **Implementação:**
  - Criação do método `apresentar()` na classe `Pessoa`
  - Sobrescrita do método nas classes filhas
  - Demonstração de diferentes comportamentos do mesmo método
- **Conceitos aplicados:**
  - Polimorfismo de método
  - Sobrescrita de métodos (@Override)
  - Comportamento dinâmico
  - Palavra-chave `@Override`

### Questão 5 - Interface
- **Objetivo:** Demonstrar uso de interfaces
- **Implementação:**
  - Criação da interface `Avaliado`
  - Implementação da interface na classe `Aluno`
  - Demonstração do método `avaliarDesempenho()`
- **Conceitos aplicados:**
  - Definição de interface
  - Implementação de interface
  - Palavra-chave `implements`
  - Contrato de métodos

## Como Executar o Projeto

1. **Compilar os arquivos:**
```bash
javac -d bin questoes/*.java
```

2. **Executar cada questão:**
```bash
java -cp bin questoes.Questao1
java -cp bin questoes.Questao2
java -cp bin questoes.Questao3
java -cp bin questoes.Questao4
java -cp bin questoes.Questao5
```

## Conceitos de POO Aplicados

1. **Classe e Objeto**
   - Demonstrado na criação básica de classes e instanciação de objetos
   - Uso de construtores para inicialização de objetos

2. **Encapsulamento**
   - Proteção de dados com atributos private
   - Controle de acesso através de getters e setters
   - Garantia de integridade dos dados

3. **Herança**
   - Reuso de código através de herança
   - Extensão de funcionalidades em classes filhas
   - Hierarquia de classes bem definida

4. **Polimorfismo**
   - Sobrescrita de métodos nas classes filhas
   - Comportamentos diferentes para o mesmo método
   - Flexibilidade na implementação

5. **Interface**
   - Definição de contratos através de interface
   - Implementação de comportamentos específicos
   - Garantia de implementação de métodos necessários

## Conclusão

Este projeto demonstra a aplicação prática dos principais conceitos de Programação Orientada a Objetos:
- Criação de classes e objetos
- Encapsulamento de dados
- Herança entre classes
- Polimorfismo de métodos
- Uso de interfaces

Cada conceito foi implementado de forma isolada em questões separadas, permitindo uma clara compreensão de cada aspecto da POO, ao mesmo tempo que demonstra como eles podem trabalhar em conjunto para criar um sistema orientado a objetos bem estruturado.