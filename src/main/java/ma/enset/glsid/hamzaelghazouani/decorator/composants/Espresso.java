package ma.enset.glsid.hamzaelghazouani.decorator.composants;

public class Espresso extends Boisson {
    public Espresso() {
        description = "Espresso";
    }

    @Override
    public double cout() {
        return 7.0; // Fixed price as per prompt
    }
}
