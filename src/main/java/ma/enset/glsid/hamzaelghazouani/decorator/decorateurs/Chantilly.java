package ma.enset.glsid.hamzaelghazouani.decorator.decorateurs;

import ma.enset.glsid.hamzaelghazouani.decorator.composants.Boisson;

public class Chantilly extends Decorateur {
    public Chantilly(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout() {
        return boisson.cout() + 0.5;
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au Chantilly";
    }
}
