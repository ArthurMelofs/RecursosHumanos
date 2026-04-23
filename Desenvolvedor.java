public class Desenvolvedor extends Funcionario {

    public Desenvolvedor(String nome, double salario){
        super(nome, salario);
    }

    @Override
    public double CalcularBonus(){
        return 500.0 + (getSalario() * 0.10);
    }
    
}
