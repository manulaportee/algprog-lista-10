package obj1;

public class Celular {
    private int tela;    
    private int camera;
    private int botoes;

    public Celular (int tela, int camera, int botoes){
        this.tela = tela;
        this.camera = camera;
        this.botoes = botoes;
    }

    //-----------------------

    public int getTela(){
        return tela;
    }

    public void setTela(int tela){
        this.tela = tela;
    }

    public int getCamera(){
        return camera;
    }

    public void setCamera(int camera){
        this.camera = camera;
    }

    public int getBotoes(){
        return botoes;
    }

    public void setBotoes(int botoes){
        this.botoes = botoes;
    }

    //-------------------------

    public void tela(){
        System.out.println("7 polegadas.");
    }

    public void camera(){
        System.out.println("48 megapixels.");
    }

    public void botoes(){
        System.out.println("Ligar e desligar.");
    }

    public static void main(String[] args) {
        Celular celular = new Celular(7, 48, 2);
        
        System.out.println(celular.getTela() + " polegadas e câmera tem a quantidade de megapixels:");
        celular.camera();
    }

}
