public class Gerente extends Funcionario {

    public Gerente(String nome , double salario){
        super(nome, salario);
    }

    @Override
    public double CalcularBonus(){
        return 2000.0;
    }

    
}