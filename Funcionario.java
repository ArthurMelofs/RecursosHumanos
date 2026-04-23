public class Funcionario {
    private  String nome;
    private double salario;

    public Funcionario(String nome, double salario){
        this.nome = nome;
        this.salario = salario;
    }

    public double CalcularBonus(){
        return 500.0;
    }

    public String getNome(){
        return nome;
    }

    public double getSalario(){
        return salario;
    }
}