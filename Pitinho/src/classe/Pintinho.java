package classe;

public class Pintinho extends Animais {
    public Pintinho() {
        super("pintinho", "piu");
    }

    @Override
    public void emitirSom() {
        for (int i = 0; i < 6; i++) {
            super.emitirSom();
        }
    }
}
