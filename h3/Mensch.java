package h3;

public class Mensch {

    public String name;
    public int gebJahr;
    public int alter;

    // Setzt den Namen
    public void setName(String name) {
        this.name = name;
    }

    // Setzt das Geburtsjahr (vierstellige Jahreszahl)
    public void setGebJahr(int gebJahr) {
        this.gebJahr = gebJahr;
    }

    // Berechnet das Alter aus dem Geburtsjahr (wir sind im Jahr 2025)
    public void setAlter() {
        int aktuellesJahr = 2025;
        this.alter = aktuellesJahr - this.gebJahr;
    }

    public String getName() {
        return name;
    }

    public int getGebJahr() {
        return gebJahr;
    }

    public int getAlter() {
        return alter;
    }
}
