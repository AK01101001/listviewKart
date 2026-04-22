package dev.end.listakartk;

public class Ksiazka {
    private String tytul;
    private String autor;
    private int liczbaStron;
    private float cena;
    private boolean wPromocji;

    public boolean iswPromocji() {
        return wPromocji;
    }

    public Ksiazka(String tytul, String autor, int liczbaStron, float cena, boolean wPromocji) {
        this.tytul = tytul;
        this.autor = autor;
        this.liczbaStron = liczbaStron;
        this.cena = cena;
        this.wPromocji = wPromocji;
    }

    @Override
    public String toString() {
        return  "tytul: " + tytul + '\n' +
                "autor: " + autor + '\n' +
                "cena: " + cena + '\n' +
                (wPromocji?"ksiazka jest w promocji":"" );
    }

    public void setwPromocji() {
        this.wPromocji = !iswPromocji();
    }
}
