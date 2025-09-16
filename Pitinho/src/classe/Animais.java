package classe;

public class Animais {
    private String nome;
    private String som;

    public Animais(String nome, String som) {
        this.nome = nome;
        this.som = som;
    }

    public String getNome() {
        return nome;
    }

    public String getSom() {
        return som;
    }

    public void emitirSom() {
        System.out.println("E o " + nome + " " + som);
    }
}


