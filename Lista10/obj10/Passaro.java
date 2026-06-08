package obj10;

public class Passaro {
    private String cor;
    private String porte;
    private String tipo;

    public Passaro (String cor, String porte, String tipo){
        this.cor = cor;
        this.porte = porte;
        this.tipo = tipo;
    }

    public String getCor(){
        return cor;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    public String getPorte(){
        return porte;
    }

    public void setPorte(String porte){
        this.porte = porte;
    }

    public String getTipo(){
        return tipo;
    }

    public void setTipo (String tipo){
        this.tipo = tipo;
    }

    public void cor(){
        System.out.println("A cor do pássaro é: ");
    }

    public void porte(){
        System.out.println("O porte do pássaro é: ");
    }

    public void tipo(){
        System.out.println("O pássaro é presa ou caçador? ");
    }

    public static void main(String[] args) {
        Passaro passaro = new Passaro("vermelho", "Médio", "Caçador");

        System.out.println("A cor do pássaro é: " + passaro.getCor());
        System.out.println("O porte do pássaro é: " + passaro.getPorte());
        System.out.println("O pássaro é presa ou caçador? " + passaro.getTipo());
    }

}
