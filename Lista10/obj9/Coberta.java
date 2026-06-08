package obj9;

public class Coberta {
    private String cor;
    private String tecido;
    private String tamanho;

    public Coberta (String cor, String tecido, String tamanho){
        this.cor = cor;
        this.tecido = tecido;
        this.tamanho = tamanho;
    }

    public String getCor(){
        return cor;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    public String getTecido(){
        return tecido;
    }

    public void setTecido(String tecido){
        this.tecido = tecido;
    }

    public String getTamanho(){
        return tamanho;
    }

    public void setTamanho(String tamanho){
        this.tamanho = tamanho;
    }

    public void cor(){
        System.out.println("A cor da coberta é: ");
    }

    public void tecido(){
        System.out.println("O tecido da coberta é: ");
    }

    public void tamanho(){
        System.out.println("A coberta é de solteiro ou casal? ");
    }

    public static void main(String[] args) {
        Coberta coberta = new Coberta("Azul", "Canelado", "Solteiro");

        System.out.println("A cor da coberta é: " + coberta.getCor());
        System.out.println("O tecido da coberta é: " + coberta.getTecido());
        System.out.println("A coberta é de solteiro ou casal? " + coberta.getTamanho());
    }

}
