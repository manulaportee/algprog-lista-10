package obj8;

public class Perfume {
    private String caminhoOlfativo;
    private String genero;
    private String jato;

    public Perfume (String caminhoOlftivo, String genero, String jato){
        this.caminhoOlfativo = caminhoOlftivo;
        this.genero = genero;
        this.jato = jato;
    }

    public String getCaminhoOlfativo(){
        return caminhoOlfativo;
    }

    public void setCaminhoOlfativo(String caminhoOlfativo){
        this.caminhoOlfativo = caminhoOlfativo;
    }

    public String getGenero(){
        return genero;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }

    public String getJato(){
        return jato;
    }

    public void setJato(String jato){
        this.jato = jato;
    }

    public void caminhoOlfativo(){
        System.out.println("O caminho olfativo do perfume é: ");
    }

    public void genero(){
        System.out.println("O gênero do perfume é:");
    }

    public void jato(){
        System.out.println("O jato do perfume é: ");
    }

    public static void main(String[] args) {
        Perfume perfume = new Perfume("Floral", "Feminino", "Normal");

        System.out.println("O caminho olfativo do perfume é: " + perfume.getCaminhoOlfativo());
        System.out.println("O gênero do perfume é: " + perfume.getGenero());
        System.out.println("O jato do perfume é: " + perfume.getJato());
    }
}
