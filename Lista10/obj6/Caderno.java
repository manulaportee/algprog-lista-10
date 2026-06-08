package obj6;

public class Caderno {
    private int quantidadeFolhas;
    private String reciclavel;
    private String modeloCapa;

    public Caderno (int quantidadeFolhas, String reciclavel, String modeloCapa){
        this.quantidadeFolhas = quantidadeFolhas;
        this.reciclavel = reciclavel;
        this.modeloCapa = modeloCapa;
    }

    public int getQuantidadeFolhas(){
        return quantidadeFolhas;
    }

    public void setQuantidadeFolhas(int quantidadeFolhas){
        this.quantidadeFolhas = quantidadeFolhas; 
    }

    public String getReciclavel(){
        return reciclavel;
    }

    public void setReciclavel(String reciclavel){
        this.reciclavel = reciclavel;
    }

    public String getModeloCapa(){
        return modeloCapa;
    }

    public void setModeloCapa(String modeloCapa){
        this.modeloCapa = modeloCapa;
    }

    public void quantidadeFolhas(){
        System.out.println("A quantidade de folhas do caderno é ");
    }

    public void reciclavel(){
        System.out.println("O caderno é reciclável?: ");
    }
    
    public void modeloCapa(){
        System.out.println("A capa é maleável ou dura?: ");
    }

    public static void main(String[] args) {
        Caderno caderno = new Caderno(80, "sim", "dura");

        System.out.println("A quantidade de folhas do caderno é: " + caderno.getQuantidadeFolhas());
        System.out.println("O caderno é reciclável?: " + caderno.getReciclavel());
        System.out.println("A capa é maleável ou dura?: " + caderno.getModeloCapa());
    }

}
