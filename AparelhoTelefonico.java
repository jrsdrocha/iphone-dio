public abstract class AparelhoTelefonico {
    protected String marca;
    protected String modelo;
    protected int armazenamento;

    AparelhoTelefonico(String marca, String modelo, int armazenamento ){
        this.marca = marca;
        this.modelo = modelo;
        this.armazenamento = armazenamento;
    }

    public void ligaAparelho(){
        System.out.println("Aparelho ligado");
    }
    public void desligarAparelho(){
        System.out.println("Aparelho desligado");
    }
    public void fazerLigacao(){
        System.out.println("Chamando...");
    }
    public void atenderLigacao(){
        System.out.println("na linha");
    }
}
