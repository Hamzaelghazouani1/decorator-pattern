package ma.enset.glsid.hamzaelghazouani.decorator.decorateurs;

import ma.enset.glsid.hamzaelghazouani.decorator.composants.Boisson;

public class Caramel extends Decorateur {
    public Caramel(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout() {
        return boisson.cout() + 0.9;
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au Caramel";
    }
}
