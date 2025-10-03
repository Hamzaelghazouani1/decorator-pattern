package ma.enset.glsid.hamzaelghazouani.decorator.decorateurs;

import ma.enset.glsid.hamzaelghazouani.decorator.composants.Boisson;

public class Chocolat extends Decorateur {
    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout() {
        return boisson.cout() + 1.2;
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au Chocolat";
    }
}
