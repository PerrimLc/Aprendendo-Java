package classe;

import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {

        List<Animais> animais = new ArrayList<>();
        animais.add(new Pintinho());
        animais.add(new Galo());
        animais.add(new Galinha());
        animais.add(new Cachorro());
        animais.add(new Gato());

        for (int i = 0; i < animais.size(); i++) {
            Animais atual = animais.get(i);

            System.out.println("Lá em casa tinha um " + atual.getNome());
            System.out.println("Lá em casa tinha um " + atual.getNome());

            atual.emitirSom();

            for (int j = i - 1; j >= 0; j--) {
                animais.get(j).emitirSom();
            }

            System.out.println(); 
        }
    }
}
