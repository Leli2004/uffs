public abstract class Aeronave extends Veiculo {
    private int tetoDeSevico;
    
    public Aeronave(String nome, int velocidadeMaxima, int tetoDeSevico) {
        super(nome, velocidadeMaxima);
        this.tetoDeSevico = tetoDeSevico;
    }

    public int getTetoDeSevico() {
        return this.tetoDeSevico;
    }

    @Override 
    public String meioDeLocomocao() {
        return "Ar";
    }

    // amplicação de contrato - só aeronaves decolam e cada um a sua maneira
    public abstract void decolar();
}