public class Element{
    public String symbol;
    public double mass;
    public int atomicNumber;
    public boolean isMetal;

    public Element(String s, double m, int an, boolean isMetal){
        symbol = s;
        mass = m;
        atomicNumber = an;
        this.isMetal = isMetal;
    }
}
