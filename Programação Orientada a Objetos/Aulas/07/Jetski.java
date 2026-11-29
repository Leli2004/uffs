public class Jetski extends Barco {

    public Jetski(String nome, int velocidadeMaxima) {
        super(nome, velocidadeMaxima, 0.3);
    }

    @Override 
    public void mover(double distanciaKm) {
        avancar(distanciaKm);
        System.out.println(getNome() + " navegou " + distanciaKm + " km \n");
    }
}