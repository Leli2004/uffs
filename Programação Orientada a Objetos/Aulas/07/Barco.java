public abstract class Barco extends Veiculo  {
    private double calado;
    
    public Barco(String nome, int velocidadeMaxima, double calado) {
        super(nome, velocidadeMaxima);
        this.calado = calado;
    }

    public double getCalado() {
        return this.calado;
    }

    @Override 
    public String meioDeLocomocao() {
        return "Agua";
    }

    // metodo concreto que somente os barcos tem
    public void ancorar() {
        System.out.println(getNome() + " ancorado \n");
    }
}