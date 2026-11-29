public abstract class Automovel extends Veiculo {
    private int rodas;

    public Automovel(String nome, int velocidadeMaxima, int rodas) {
        super(nome, velocidadeMaxima);
        this.rodas = rodas;
    }

    public int getRodas() {
        return this.rodas;
    }    

    @Override 
    public String meioDeLocomocao() {
        return "Terra firme";
    }
}