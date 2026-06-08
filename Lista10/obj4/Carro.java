package obj4;

public class Carro {
    private int velocidade;
    private int volumeBuzina;
    private String pedal;

    public Carro (int velocidade, int volumeBuzina, String pedal){
        this.velocidade = velocidade;
        this.volumeBuzina = volumeBuzina;
        this.pedal = pedal;
    }

    //--------------------------------------------------------------

    public int getVelocidade(){
        return velocidade;
    }

    public void setVelocidade (int velocidade){
        this.velocidade = velocidade;
    }

    public int getVolumeBuzina(){
        return volumeBuzina;
    }

    public void setVolumeBuzina (int volumeBuzina){
        this.volumeBuzina = volumeBuzina;
    }

    public String getPedal(){
        return pedal;
    }

    public void setPedal (String pedal){
        this.pedal = pedal;
    }

    //-------------------------------------------------------------

    public void velocidade(){
        System.out.println("A velocidade do carro, em km/h, é de: ");
    }

    public void volumeBuzina(){
        System.out.println("O volume da buzina, em decibéis, é de: ");
    }

    public void pedal(){
        System.out.println("Qual(is) o(s) pedal(is) que está(ão) sendo usado(s) no momento?");
    }

    //-------------------------------------------------------------

    public static void main(String[] args) {
        Carro carro = new Carro(60, 10, "Acelerador");

        System.out.println("A velocidade do carro, em km/h, é de: " + carro.getVelocidade());
        System.out.println("O volume da buzina, em decibéis, é de: " + carro.getVolumeBuzina());
        System.out.println("Qual(is) o(s) pedal(is) que está(ão) sendo usado(s) no momento?: " + carro.getPedal());
    }
}
