public class Principal {

    public static void main(String[] args) {
        
        Desenvolvedor dev = new Desenvolvedor("Carlos", 5000.0);
        Gerente gerente = new Gerente("Fabio", 8000.0);

        System.out.println("O bônus de " + dev.getNome() + " é R$ " + dev.CalcularBonus());
        System.out.println("O bônus de " + gerente.getNome() + " é R$ "+ gerente.CalcularBonus());
    }
}
