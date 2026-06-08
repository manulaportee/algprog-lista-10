package obj3;

public class Animal {
    private int decibeisSom;
    private String alimentacao;
    private String tipoAnimal;

    public Animal (int decibeisSom, String alimentacao, String tipoAnimal){
        this.decibeisSom = decibeisSom;
        this.alimentacao = alimentacao;
        this.tipoAnimal = tipoAnimal;
    }

    //---------------------------------

    public int getDecibeisSom(){
        return decibeisSom;
    }

    public void setDecibeisSom(int decibeisSom){
        this.decibeisSom = decibeisSom;
    }

    public String getAlimentacao(){
        return alimentacao;
    }

    public void setAlimentacao(String alimentacao){
        this.alimentacao = alimentacao;
    }

    public String setTipoAnimal(){
        return tipoAnimal;
    }

    public void setTipoAnimal(String tipoAnimal){
        this.tipoAnimal = tipoAnimal;
    }

    //---------------------------------------------

    public void decibeisSom(){
        System.out.println("Os decibéis do som emitido pelo animal é: ");
    }

    public void alimentacao(){
        System.out.println("O animal tem dieta: ");
    }

    public void tipoAnimal(){
        System.out.println("O animal é um(a): ");
    }

    //---------------------------------------------

    public static void main(String[] args) {
        Animal animal = new Animal(114,"carnívoro" , "Leão");
        
        System.out.println(animal.getDecibeisSom() + " é a quantidade de decíbeis emitida pelo animal.");
        System.out.println(animal.getAlimentacao() + " é a dieta do animal.");
    }
}