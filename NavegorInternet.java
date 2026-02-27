public class NavegorInternet {
    protected String nome;

    NavegorInternet(String nome){
        this.nome = nome;
    }

    public void conectarInternet(){
        System.out.println(" Conectado ");
    }
    public void exibirPagina(){
        System.out.println(" Pagina Exibida ");
    }
    public void adcionarNovaAba(){
        System.out.println(" Nova aba aberta ");
    }
    public void atualizarPagina(){
        System.out.println(" Pagina atualizada ");
    }
}
