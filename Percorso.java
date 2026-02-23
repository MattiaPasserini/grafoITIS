// Manara Francesco, Passerini Mattia, 4AI

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Percorso {
    private List<Vertice> percorso;
    private int lunghezzaPercorso;

    public Percorso(List<Vertice> percorso, int lunghezzaPercorso) {
        this.percorso = percorso;
        this.lunghezzaPercorso = lunghezzaPercorso;
    }

    private void setPercorso(List<Vertice> percorso) {
        if (percorso != null) {
            this.percorso = percorso;
        } else {
            this.percorso = Collections.emptyList();
        }
    }

    public int getLunghezzaPercorso() {
        return lunghezzaPercorso;
    }

    public List<Vertice> getPercorso() {
        return new ArrayList<Vertice>(percorso);
    }
}
