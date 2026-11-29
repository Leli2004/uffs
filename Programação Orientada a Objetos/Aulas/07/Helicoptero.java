public class Helicoptero extends Aeronave implements MeioDeResgate {

    public Helicoptero(String nome, int velocidadeMaxima, int tetoDeSevico) {
        super(nome, velocidadeMaxima, tetoDeSevico);
    }

    @Override 
    public void decolar() {
        System.out.println(getNome() + " subiu na vetical, sem pista. \n");
    }

    @Override 
    public void mover(double distanciaKm) {
        avancar(distanciaKm);
        System.out.println(getNome() + " cruzou " + distanciaKm + " km a " + getTetoDeSevico() + " pés. \n");
    }

    // metodos de contrato com a interface -> MeioDeResgate
    @Override
    public void atenderOcorrencia(String local) {
        System.out.println(getNome() + " saiu para " + local + " com " + CAPACIDADE_MINIMA + "socoristas a bordo. \n");
    }
}