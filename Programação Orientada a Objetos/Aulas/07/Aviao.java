public class Aviao extends Aeronave {
    private int assentos;

    public Aviao(String nome, int velocidadeMaxima, int tetoDeSevico, int assentos) {
        super(nome, velocidadeMaxima, tetoDeSevico);
        this.assentos = assentos;
    }

    public int getAssentos() {
        return this.assentos;
    }

    @Override 
    public void decolar() {
        System.out.println(getNome() + " acelerou na pista e decolou com sucesso.");
    }

    @Override 
    public void mover(double distanciaKm) {
        avancar(distanciaKm);
        System.out.println(getNome() + " cruzou " + distanciaKm + " km a " + getTetoDeSevico() + " pés. \n");
    }
}