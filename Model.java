import java.util.Comparator;

public class Model implements Comparable<Model> {
    public enum priority
    {HIGH, MEDIUM, LOW};
    priority p;

    public Model(priority p) {
        this.p = p;
    }

    @Override
    public int compareTo(Model o) {
       return (this.p.ordinal()-o.p.ordinal());
    }

    @Override
    public String toString() {
        return "Model{" +
                "p=" + p +
                '}';
    }
}
