public class Iphone extends AparelhoTelefonico implements ReprodutorMusical {
    NavegorInternet explore;
     Iphone(String marca, String modelo, int armazenamento) {
        super(marca, modelo, armazenamento);
        explore = new NavegorInternet("Internet Explore");
    }
    @Override
    public void tocar() {
        System.out.println("MusicPlayer Tocando");
    }
    @Override
    public void pausar() {
        System.out.println("Em pausa");
    }
    @Override
    public String selecionarMusica(String nomeDaMusica) {
        return nomeDaMusica + "selecionada";
    }
}
