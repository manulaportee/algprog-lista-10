package obj5;

public class Gato {
    private int velocidade;
    private String alimentacao;
    private String coloracao;

    public Gato (int velocidade, String alimentacao, String coloracao){
        this.velocidade = velocidade;
        this.alimentacao = alimentacao;
        this.coloracao = coloracao;
    }

    //------------------------------------------------------------------

    public int getVelocidade(){
        return velocidade;
    }

    public void setVelocidade(int velocidade){
        this.velocidade = velocidade;
    }

    public String getAlimentacao(){
        return alimentacao;
    }

    public void setAlimentacao(String alimentacao){
        this.alimentacao = alimentacao;
    }

    public String getColoracao(){
        return coloracao;
    }

    public void setColoracao(String coloracao){
        this.coloracao = coloracao;
    }

    //------------------------------------------------------------------

    public void velocidade(){
        System.out.println("A velocidade do gato, em m/s, é de: ");
    }

    public void alimentacao(){
        System.out.println("Qual é a alimentação semanal do gato?: ");
    }

    public void coloracao(){
        System.out.println("Qual é a coloração do gato?: ");
    }

    //------------------------------------------------------------------

    public static void main(String[] args) {
        Gato gato = new Gato(2, "Peixe", "Preto");

        System.out.println("A velocidade do gato, em m/s, é de: "+ gato.getVelocidade());
        System.out.println("Qual é a alimentação semanal do gato?: " + gato.getAlimentacao());
        System.out.println("Qual é a coloração do gato?: " + gato.getColoracao());
    }

}
