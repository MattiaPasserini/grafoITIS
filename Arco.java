// Manara Francesco, Passerini Mattia, 4AI

public class Arco {
    private Vertice destinazione;
    private int peso;

    public Arco(Vertice destinazione, int peso)
    {
        setDestinazione(destinazione);
        setPeso(peso);
    }

    public Vertice getDestinazione() {
        return new Vertice(destinazione);
    }

    public int getPeso() {
        return this.peso;
    }

    public void setDestinazione(Vertice destinazione) {
        if (destinazione == null) {
            throw new NullPointerException("Nessuna destinazione");
        }
        this.destinazione = destinazione;
    }

    public void setPeso(int peso) {
        if (peso < 0) {
            throw new IllegalArgumentException("Numero non valido");
        }
        this.peso = peso;
    }
}
