// Manara Francesco, Passerini Mattia, 4AI

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GrafoPerlasca g = new GrafoPerlasca();
        System.out.println("Questo navigatore ti dirà quale percorso è il più breve per giungere all'aula desiderata.");
        System.out.println("Inserisci le aule di partenza e arrivo e otterrai l'elenco di aule da superare per arrivare a destinazione.");
        stampaPercorso(g);
    }

    public static void stampaPercorso(GrafoPerlasca g) {
        String labelSorgente = "", labelArrivo = "", stampa = "";

        try {
            labelSorgente = MyUtility.leggiString("Inserisci l'aula di partenza: ");
            labelArrivo = MyUtility.leggiString("Inserisci l'aula di arrivo: ");
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
        Vertice sorgente = g.getVertice(labelSorgente);
        Vertice arrivo = g.getVertice(labelArrivo);

        if (sorgente != null && arrivo != null) {
            Percorso percorsoPersonalizzato = g.calcolaPercorsoMinore(sorgente, arrivo);
            List<Vertice> percorso = percorsoPersonalizzato.getPercorso();
            if (!percorso.isEmpty()) {
                stampa = "";

                for (int i = 0; i < percorso.size(); i++) {
                    if (isScala(percorso.get(i)) && isScala(percorso.get(i + 1)) && isScala(percorso.get(i + 2))) {
                        if (scendiScala(percorso.get(i), percorso.get(i + 1))) {
                            stampa += "Scendi la scala (due piani)";
                        } else {
                            stampa += "Sali la scala (due piani)";
                        }
                        i += 2;
                    } else if (isScala(percorso.get(i)) && isScala(percorso.get(i + 1))) {
                        if (scendiScala(percorso.get(i), percorso.get(i + 1))) {
                            stampa += "Scendi la scala (un piano)";
                        } else {
                            stampa += "Sali la scala (un piano)";
                        }
                        i++;
                    } else {
                        stampa += percorso.get(i).getLabel();
                    }
                    if (i < percorso.size() - 1) {
                        stampa += " -> ";
                    }
                }
                System.out.println("Segui questo percorso:");
                System.out.println(stampa);
                System.out.println("Distanza: " + percorsoPersonalizzato.getLunghezzaPercorso() + " m");
            }
        } else {
            System.out.println("Nessun percorso esistente.");
        }
    }

    private static boolean isScala(Vertice v) {
        List<Vertice> scale = new ArrayList<>();
        scale.add(new Vertice("Scala Nord"));
        scale.add(new Vertice("Scala Sud"));
        scale.add(new Vertice("Scala Est"));
        scale.add(new Vertice("Scala1 Nord"));
        scale.add(new Vertice("Scala1 Sud"));
        scale.add(new Vertice("Scala1 Est"));
        scale.add(new Vertice("Scala2 Sud"));

        for (Vertice s : scale) {
            if (s.equals(v)) {
                return true;
            }
        }
        return false;
    }

    private static boolean scendiScala(Vertice v1, Vertice v2) {
        int ris = v1.compareTo(v2);
        return ris > 0;
    }

}
