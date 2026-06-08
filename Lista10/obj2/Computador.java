package obj2;

public class Computador {
    private String teclado;
    private int tela;
    private String entrada;

    public Computador (String teclado, int tela, String entrada){
        this.teclado = teclado;
        this.tela = tela;
        this.entrada = entrada;
    }

    //---------------------------------

    public String getTeclado(){
        return teclado;
    }

    public void setTeclado(String teclado){
        this.teclado = teclado;
    }

    public int getTela(){
        return tela;
    }

    public void setTela(int tela){
        this.tela = tela;
    }

    public String getEntrada(){
        return entrada;
    }

    //-----------------------------

    public void teclado(){
        System.out.println("Teclas inseridas: ");
    }

    public void tela(){
        System.out.println("Polegadas da tela: ");
    }

    public void entrada(){
        System.out.println("Cursor ou mouse?");
    }

    public static void main(String[] args) {
        Computador computador = new Computador("wasd", 14, "mouse");

        System.out.println(computador.getTeclado() + " são as teclas inseridas");
        System.out.println(computador.getTela() + " polegadas.");
    }
}
