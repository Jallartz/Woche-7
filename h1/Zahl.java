package h1;

public class Zahl {

    public boolean even;
    public boolean small;
    public boolean positive;
    public int num;

    
    public void setEven() {
        int betrag = num;
        if (betrag < 0) {
            betrag = -betrag;
        }
        even = (betrag % 2 == 0);
    }

    public void setPositive() {
        positive = (num > 0);
    }

    public void setSmall() {
        small = (num < 100);
    }
}
