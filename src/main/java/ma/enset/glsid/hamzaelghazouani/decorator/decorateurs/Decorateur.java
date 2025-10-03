package ma.enset.glsid.hamzaelghazouani.decorator.decorateurs;

import ma.enset.glsid.hamzaelghazouani.decorator.composants.Boisson;

public abstract class Decorateur extends Boisson {
    protected Boisson boisson;

    public Decorateur(Boisson boisson) {
        this.boisson = boisson;
    }

    public abstract double cout();
}
