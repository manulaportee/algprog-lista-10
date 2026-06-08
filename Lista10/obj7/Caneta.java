package obj7;

public class Caneta {
    private String tampa;
    private String material;
    private String cor;

    public Caneta (String tampa, String material, String cor){
    this.tampa = tampa;
    this.material = material;
    this.cor = cor;
    }

    public String getTampa(){
        return tampa;
    }

    public void setTampa(String tampa){
        this.tampa = tampa;
    }

    public String getMaterial(){
        return material;
    }

    public void setMaterial(String material){
        this.material = material;
    }

    public String getCor(){
        return cor;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    public void tampa(){
        System.out.println("A caneta está tampada?: ");
    }

    public void material(){
        System.out.println("Qual o material da caneta?: ");
    }

    public void cor(){
        System.out.println("Qual a cor da caneta?: ");
    }

    public static void main(String[] args) {
        Caneta caneta = new Caneta("Sim", "Plástico", "Preta");

        System.out.println("A caneta está tampada?: " + caneta.getTampa());
        System.out.println("Qual o material da caneta?: " + caneta.getMaterial());
        System.out.println("Qual a cor da caneta?: " + caneta.getCor());
    }


}
