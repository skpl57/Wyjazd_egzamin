package com.example.wakacjekartkowka;

public class Wyjazd {
    private final String nazwa;
    private final String miejsce;
    private final int koszt;
    private final String miesiacWyjazdu;
    private final String miesiacPrzyjazdu;
    private final int dzienWyjazdu;
    private final int dzienPrzyjazdu;

    public Wyjazd(String nazwa, String miejsce, int koszt, String miesiacWyjazdu, String miesiacPrzyjazdu, int dzienWyjazdu, int dzienPrzyjazdu) {
        this.nazwa = nazwa;
        this.miejsce = miejsce;
        this.koszt = koszt;
        this.miesiacWyjazdu = miesiacWyjazdu;
        this.miesiacPrzyjazdu = miesiacPrzyjazdu;
        this.dzienWyjazdu = dzienWyjazdu;
        this.dzienPrzyjazdu = dzienPrzyjazdu;
    }

    @Override
    public String toString() {
        return "Wyjazd: '" +
                nazwa + "' w/do " + miejsce +
                "\nKoszt: " + koszt +
                "zł\nWyjazd: " + dzienWyjazdu + " " + miesiacWyjazdu +
                "\nPrzyjazd: " + dzienPrzyjazdu + " " + miesiacPrzyjazdu;
    }
}
