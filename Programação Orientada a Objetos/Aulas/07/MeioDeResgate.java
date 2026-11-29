public interface MeioDeResgate {
    int CAPACIDADE_MINIMA = 2;
    
    // na interface tudo é publico
    void atenderOcorrencia(String local);

    default String protocolo() {
        return "Protocolo padrão: avisar a centrar, deslocar-se e resgatar. \n";
    }
}