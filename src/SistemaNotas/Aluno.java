package SistemaNotas;

public class Aluno {

    // Atributos privados
	
    private String nome;
    private String matricula;
    private double nota1;
    private double nota2;
    private double nota3;

    // Construtor parametrizado
    
    public Aluno(String nome, String matricula) {

        this.nome = nome;
        this.matricula = matricula;

        nota1 = 0.0;
        nota2 = 0.0;
        nota3 = 0.0;
    }

    // Construtor default
    
    public Aluno() {

        nome = "Paulo";
        matricula = "103";

        nota1 = 0.0;
        nota2 = 0.0;
        nota3 = 0.0;
    }

    // Método para lançar notas
    
    public void lancarNotas(double n1, double n2, double n3) {

        nota1 = n1;
        nota2 = n2;
        nota3 = n3;
    }

    // Método para calcular média
    
    public double calcularMedia() {

        double media;

        media = (nota1 + nota2 + nota3) / 3;

        return media;
    }

    // Método para verificar situação
    
    public String verificarSituacao() {

        double media = calcularMedia();

        if (media >= 6.0) 
        {

            return "APROVADO";

        } 
        else if (media >= 4.0) 
        {

            return "RECUPERACAO";

        } 
        else 
        {

            return "REPROVADO";
        }
    }

    // Método para exibir boletim
    
    public void exibirBoletim() {

        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);

        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Nota 3: " + nota3);

        System.out.printf("Média: %.2f\n", calcularMedia());

        System.out.println("Situação: " + verificarSituacao());

        System.out.println("----------------------------");
    }

    // Método para nome
    
    public String getNome() {return nome;}

    // Método para média
    
    public double getMedia() {return calcularMedia();}
}


