// Manara Francesco, Passerini Mattia, 4AI

import java.util.Objects;

public class Vertice implements Comparable<Vertice> {
    private String label;

    public Vertice(String label) {
        setLabel(label);
    }

    public Vertice(Vertice v) {
        setLabel(v.label);
    }

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String label) {
        if (label.isEmpty()) {
            throw new IllegalArgumentException("Numero non valido");
        }
        this.label = label;
    }

    @Override
    public int compareTo(Vertice altro) {
        return this.label.compareTo(altro.label);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Vertice))
            return false;
        Vertice altroV = (Vertice) obj;
        return Objects.equals(this.label, altroV.label);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.label);
    }
}
