// Manara Francesco, Passerini Mattia, 4AI

import java.util.*;

public class GrafoPerlasca {
    private Map<Vertice, List<Arco>> adiacenze;

    public GrafoPerlasca() {
        adiacenze = new HashMap<>();
        costruisciPianoTerra();
        costruisciPrimoPiano();
        costruisciSecondoPiano();
    }

    public Vertice getVertice(String label) {
        Set<Vertice> vertici = adiacenze.keySet();
        for (Vertice v : vertici) {
            if (v.getLabel().equalsIgnoreCase(label)) {
                return new Vertice(v);
            }
        }
        return null;
    }

    private void aggiungiVertice(Vertice v) {
        adiacenze.putIfAbsent(v, new ArrayList<>());
    }

    private void rimuoviVertice(Vertice v) {
        if (v == null) {
            throw new NullPointerException("Vertice non valido");
        }
        // Rimuove gli archi uscenti da v
        adiacenze.remove(v);

        // Rimuove tutti gli archi entranti in v
        for (List<Arco> lista : adiacenze.values()) {
            Iterator<Arco> it = lista.iterator();
            while (it.hasNext()) {
                Arco arco = it.next();
                if (arco.getDestinazione().equals(v)) {
                    it.remove();
                }
            }
        }
    }

    private void aggiungiArco(Vertice partenza, Vertice arrivo, int peso) {
        adiacenze.get(partenza).add(new Arco(arrivo, peso));
    }

    private void rimuoviArco(Vertice v1, Vertice v2) {
        if (v1 == null || v2 == null) {
            throw new IllegalArgumentException("Vertice non valido");
        }
        List<Arco> archiV1 = adiacenze.get(v1);
        List<Arco> archiV2 = adiacenze.get(v2);
        Iterator<Arco> it = archiV1.iterator();
        while (it.hasNext()) {
            Arco arco = it.next();
            if (arco.getDestinazione().equals(v2)) {
                it.remove();
            }
        }
        it = archiV2.iterator();
        while (it.hasNext()) {
            Arco arco = it.next();
            if (arco.getDestinazione().equals(v1)) {
                it.remove();
            }
        }

    }

    public String stampaGrafo() {
        String ris = "";
        Set<Vertice> vertici = adiacenze.keySet();
        for (Vertice v : vertici) {
            List<Arco> archiV = adiacenze.get(v);
            ris += v.getLabel() + " -> [";
            int size = archiV.size();
            for (int i = 0; i < size; i++) {
                ris += archiV.get(i).getDestinazione().getLabel();
                if (i < size - 1) {
                    ris += "][";
                }
            }
            ris += "]\n";
        }
        return ris;
    }

    // Implementa l'algoritmo di Dijkstra per trovare il percorso minore da 'sorgente' a 'arrivo'
    public Percorso calcolaPercorsoMinore(Vertice sorgente, Vertice arrivo) {
        // 1. SETUP: Strutture dati
        Map<Vertice, Integer> distanze = new HashMap<>();
        Map<Vertice, Vertice> precedenti = new HashMap<>();
        Set<Vertice> visitati = new HashSet<>();

        int lungPerc = 0;

        // Inizializza tutte le distanze a Infinito (Integer.MAX_VALUE)
        for (Vertice v : adiacenze.keySet()) {
            distanze.put(v, Integer.MAX_VALUE);
        }
        distanze.put(sorgente, 0); // La distanza della sorgente da se stessa è 0

        // Coda di priorità che ordina i nodi in base alla distanza minore
        PriorityQueue<NodoDistanza> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.distanza));
        pq.add(new NodoDistanza(sorgente, 0));

        // 2. CICLO PRINCIPALE
        while (!pq.isEmpty()) {
            // Estrai il nodo con la distanza minima
            Vertice u = pq.poll().vertice;

            // Se il nodo appena estratto (che garantisce la distanza minima) è la destinazione, ci fermiamo
            if (u.equals(arrivo)) {
                return ricostruisciPercorso(precedenti, arrivo, lungPerc);
            }

            // Se l'abbiamo già visitato, saltiamo
            if (visitati.contains(u)) continue;
            visitati.add(u);

            // 3. RILASSAMENTO (Relaxation)
            List<Arco> vicini = adiacenze.getOrDefault(u, new ArrayList<>());
            for (Arco arco : vicini) {
                Vertice v = arco.getDestinazione();

                if (visitati.contains(v)) continue; // Ignora i nodi già chiusi

                int nuovaDistanza = distanze.get(u) + arco.getPeso();
                lungPerc = nuovaDistanza;

                // Se trovo un percorso più breve, aggiorno la distanza
                if (nuovaDistanza < distanze.get(v)) {
                    distanze.put(v, nuovaDistanza);
                    precedenti.put(v, u); // Salvo da dove vengo per ricostruire il percorso
                    pq.add(new NodoDistanza(v, nuovaDistanza)); // Aggiungo alla coda
                }
            }
        }
        // Se non esiste un percorso restituisce null
        return null;
    }

    private Percorso ricostruisciPercorso(Map<Vertice, Vertice> precedenti, Vertice arrivo, int lungPerc) {
        List<Vertice> percorso = new ArrayList<>();
        Vertice corrente = arrivo;

        // Risaliamo i "precedenti" finché ne troviamo uno
        while (corrente != null) {
            percorso.add(corrente);
            corrente = precedenti.get(corrente);
        }

        // La lista è arrivo -> sorgente, deve essere invertita
        Collections.reverse(percorso);
        return new Percorso(percorso, lungPerc);
    }

    private void costruisciPianoTerra() {
        // Costruisce i vertici
        aggiungiVertice(new Vertice("Ingresso"));
        aggiungiVertice(new Vertice("Aula Magna"));
        aggiungiVertice(new Vertice("Scala Nord"));
        aggiungiVertice(new Vertice("Aula 24"));
        aggiungiVertice(new Vertice("Aula 27"));
        aggiungiVertice(new Vertice("Aula 25"));
        aggiungiVertice(new Vertice("Ene"));
        aggiungiVertice(new Vertice("Auto"));
        aggiungiVertice(new Vertice("Tecn"));
        aggiungiVertice(new Vertice("Aula 28"));
        aggiungiVertice(new Vertice("Scala Est"));
        aggiungiVertice(new Vertice("Aula 1"));
        aggiungiVertice(new Vertice("Info4"));
        aggiungiVertice(new Vertice("Aula 2"));
        aggiungiVertice(new Vertice("Lab Fisica"));
        aggiungiVertice(new Vertice("Aula 3"));
        aggiungiVertice(new Vertice("Info3"));
        aggiungiVertice(new Vertice("Aula 4"));
        aggiungiVertice(new Vertice("Lab Chimica"));
        aggiungiVertice(new Vertice("Aula 5"));
        aggiungiVertice(new Vertice("Bagni Sud"));
        aggiungiVertice(new Vertice("Scala Sud"));
        aggiungiVertice(new Vertice("Aula 6"));
        aggiungiVertice(new Vertice("Aula 7"));
        // Per collegamenti al primo piano
        aggiungiVertice(new Vertice("Scala1 Nord"));
        aggiungiVertice(new Vertice("Scala1 Est"));
        aggiungiVertice(new Vertice("Scala1 Sud"));

        // Costruisce gli archi uscenti dal vertice 'Ingresso'
        aggiungiArco(new Vertice("Ingresso"), new Vertice("Aula Magna"), 3);
        aggiungiArco(new Vertice("Ingresso"), new Vertice("Scala Est"), 5);
        aggiungiArco(new Vertice("Ingresso"), new Vertice("Aula 28"), 5);
        aggiungiArco(new Vertice("Ingresso"), new Vertice("Aula 1"), 10);
        aggiungiArco(new Vertice("Ingresso"), new Vertice("Info4"), 10);

        // Costruisce gli archi uscenti dal vertice 'Aula Magna'
        aggiungiArco(new Vertice("Aula Magna"), new Vertice("Ingresso"), 3);
        aggiungiArco(new Vertice("Aula Magna"), new Vertice("Scala Nord"), 13);
        aggiungiArco(new Vertice("Aula Magna"), new Vertice("Aula 24"), 9);
        aggiungiArco(new Vertice("Aula Magna"), new Vertice("Aula 27"), 10);

        // Costruisce gli archi uscenti dal vertice 'Scala Nord'
        // Piano terra
        aggiungiArco(new Vertice("Scala Nord"), new Vertice("Aula Magna"), 13);
        aggiungiArco(new Vertice("Scala Nord"), new Vertice("Aula 27"), 8);
        aggiungiArco(new Vertice("Scala Nord"), new Vertice("Aula 24"), 9);
        // Primo piano
        aggiungiArco(new Vertice("Scala Nord"), new Vertice("Scala1 Nord"), 6);
        aggiungiArco(new Vertice("Scala1 Nord"), new Vertice("Scala Nord"), 6);

        // Costruisce gli archi uscenti dal vertice 'Aula 24'
        aggiungiArco(new Vertice("Aula 24"), new Vertice("Aula Magna"), 9);
        aggiungiArco(new Vertice("Aula 24"), new Vertice("Scala Nord"), 9);
        aggiungiArco(new Vertice("Aula 24"), new Vertice("Aula 27"), 3);
        aggiungiArco(new Vertice("Aula 24"), new Vertice("Aula 25"), 6);

        // Costruisce gli archi uscenti dal vertice 'Aula 27'
        aggiungiArco(new Vertice("Aula 27"), new Vertice("Aula Magna"), 10);
        aggiungiArco(new Vertice("Aula 27"), new Vertice("Scala Nord"), 8);
        aggiungiArco(new Vertice("Aula 27"), new Vertice("Aula 24"), 3);
        aggiungiArco(new Vertice("Aula 27"), new Vertice("Ene"), 6);

        // Costruisce gli archi uscenti dal vertice 'Aula 25'
        aggiungiArco(new Vertice("Aula 25"), new Vertice("Aula 24"), 6);
        aggiungiArco(new Vertice("Aula 25"), new Vertice("Ene"), 3);
        aggiungiArco(new Vertice("Aula 25"), new Vertice("Auto"), 5);

        // Costruisce gli archi uscenti dal vertice 'Ene'
        aggiungiArco(new Vertice("Ene"), new Vertice("Aula 27"), 6);
        aggiungiArco(new Vertice("Ene"), new Vertice("Aula 25"), 3);
        aggiungiArco(new Vertice("Ene"), new Vertice("Tecn"), 3);

        // Costruisce gli archi uscenti dal vertice 'Auto'
        aggiungiArco(new Vertice("Auto"), new Vertice("Aula 25"), 5);
        aggiungiArco(new Vertice("Auto"), new Vertice("Tecn"), 3);

        // Costruisce gli archi uscenti dal vertice 'Tecn'
        aggiungiArco(new Vertice("Tecn"), new Vertice("Ene"), 3);
        aggiungiArco(new Vertice("Tecn"), new Vertice("Auto"), 3);

        // Costruisce gli archi uscenti dal vertice 'Aula 28'
        aggiungiArco(new Vertice("Aula 28"), new Vertice("Ingresso"), 5);

        // Costruisce gli archi uscenti dal vertice 'Scala Est'
        // Piano terra
        aggiungiArco(new Vertice("Scala Est"), new Vertice("Ingresso"), 5);
        aggiungiArco(new Vertice("Scala Est"), new Vertice("Aula 1"), 8);
        // Primo piano
        aggiungiArco(new Vertice("Scala Est"), new Vertice("Scala1 Est"), 6);
        aggiungiArco(new Vertice("Scala1 Est"), new Vertice("Scala Est"), 6);


        // Costruisce gli archi uscenti dal vertice 'Aula 1'
        aggiungiArco(new Vertice("Aula 1"), new Vertice("Scala Est"), 8);
        aggiungiArco(new Vertice("Aula 1"), new Vertice("Ingresso"), 10);
        aggiungiArco(new Vertice("Aula 1"), new Vertice("Info4"), 3);
        aggiungiArco(new Vertice("Aula 1"), new Vertice("Aula 2"), 5);

        // Costruisce gli archi uscenti dal vertice 'Info4'
        aggiungiArco(new Vertice("Info4"), new Vertice("Aula 1"), 3);
        aggiungiArco(new Vertice("Info4"), new Vertice("Ingresso"), 10);

        // Costruisce gli archi uscenti dal vertice 'Aula 2'
        aggiungiArco(new Vertice("Aula 2"), new Vertice("Aula 1"), 5);
        aggiungiArco(new Vertice("Aula 2"), new Vertice("Lab Fisica"), 3);
        aggiungiArco(new Vertice("Aula 2"), new Vertice("Aula 3"), 5);

        // Costruisce gli archi uscenti dal vertice 'Lab Fisica'
        aggiungiArco(new Vertice("Lab Fisica"), new Vertice("Aula 2"), 3);
        aggiungiArco(new Vertice("Lab Fisica"), new Vertice("Aula 3"), 4);
        aggiungiArco(new Vertice("Lab Fisica"), new Vertice("Info3"), 5);

        // Costruisce gli archi uscenti dal vertice 'Aula 3'
        aggiungiArco(new Vertice("Aula 3"), new Vertice("Lab Fisica"), 4);
        aggiungiArco(new Vertice("Aula 3"), new Vertice("Info3"), 4);
        aggiungiArco(new Vertice("Aula 3"), new Vertice("Aula 2"), 5);
        aggiungiArco(new Vertice("Aula 3"), new Vertice("Aula 4"), 5);

        // Costruisce gli archi uscenti dal vertice 'Info3'
        aggiungiArco(new Vertice("Info3"), new Vertice("Aula 3"), 4);
        aggiungiArco(new Vertice("Info3"), new Vertice("Lab Fisica"), 5);

        // Costruisce gli archi uscenti dal vertice 'Aula 4'
        aggiungiArco(new Vertice("Aula 4"), new Vertice("Aula 3"), 5);
        aggiungiArco(new Vertice("Aula 4"), new Vertice("Aula 5"), 5);

        // Costruisce gli archi uscenti dal vertice 'Lab Chimica'
        aggiungiArco(new Vertice("Lab Chimica"), new Vertice("Aula 5"), 3);
        aggiungiArco(new Vertice("Lab Chimica"), new Vertice("Bagni Sud"), 3);

        // Costruisce gli archi uscenti dal vertice 'Aula 5'
        aggiungiArco(new Vertice("Aula 5"), new Vertice("Lab Chimica"), 3);
        aggiungiArco(new Vertice("Aula 5"), new Vertice("Aula 4"), 5);

        // Costruisce gli archi uscenti dal vertice 'Bagni Sud'
        aggiungiArco(new Vertice("Bagni Sud"), new Vertice("Lab Chimica"), 3);
        aggiungiArco(new Vertice("Bagni Sud"), new Vertice("Scala Sud"), 5);

        // Costruisce gli archi uscenti dal vertice 'Scala Sud'
        // Piano terra
        aggiungiArco(new Vertice("Scala Sud"), new Vertice("Bagni Sud"), 5);
        aggiungiArco(new Vertice("Scala Sud"), new Vertice("Aula 6"), 2);
        // Primo piano
        aggiungiArco(new Vertice("Scala Sud"), new Vertice("Scala1 Sud"), 6);
        aggiungiArco(new Vertice("Scala1 Sud"), new Vertice("Scala Sud"), 6);

        // Costruisce gli archi uscenti dal vertice 'Aula 6'
        aggiungiArco(new Vertice("Aula 6"), new Vertice("Scala Sud"), 2);
        aggiungiArco(new Vertice("Aula 6"), new Vertice("Aula 7"), 5);

        // Costruisce gli archi uscenti dal vertice 'Aula 7'
        aggiungiArco(new Vertice("Aula 7"), new Vertice("Aula 6"), 5);
    }

    private void costruisciPrimoPiano() {
        // Costruisce i vertici
        aggiungiVertice(new Vertice("Vicepresidenza"));
        aggiungiVertice(new Vertice("Server"));
        aggiungiVertice(new Vertice("Info2"));
        aggiungiVertice(new Vertice("Aula 23"));
        aggiungiVertice(new Vertice("Aula 22"));
        aggiungiVertice(new Vertice("Aula 21"));
        aggiungiVertice(new Vertice("Aula 17"));
        aggiungiVertice(new Vertice("Aula 18"));
        aggiungiVertice(new Vertice("Aula 19"));
        aggiungiVertice(new Vertice("Aula 20"));
        aggiungiVertice(new Vertice("Segreteria"));
        aggiungiVertice(new Vertice("Aula 8"));
        aggiungiVertice(new Vertice("Aula 9"));
        aggiungiVertice(new Vertice("Ele"));
        aggiungiVertice(new Vertice("Aula 10"));
        aggiungiVertice(new Vertice("Aula 11"));
        aggiungiVertice(new Vertice("Info1"));
        aggiungiVertice(new Vertice("Aula 12"));
        aggiungiVertice(new Vertice("Bagni1 Sud"));
        aggiungiVertice(new Vertice("Aula 13"));
        aggiungiVertice(new Vertice("Aula 14"));
        // Per collegamento al secondo piano
        aggiungiVertice(new Vertice("Scala2 Sud"));
        // 'Scala1 Nord', 'Scala1 Est' e 'Scala1 Sud' create e collegate al piano terra nel metodo 'costruisciPianoTerra()'

        // Costruisce gli archi uscenti dal vertice 'Vicepresidenza'
        aggiungiArco(new Vertice("Vicepresidenza"), new Vertice("Server"), 9);
        aggiungiArco(new Vertice("Vicepresidenza"), new Vertice("Segreteria"), 10);
        aggiungiArco(new Vertice("Vicepresidenza"), new Vertice("Scala1 Est"), 11);

        // Costruisce gli archi uscenti dal vertice 'Server'
        aggiungiArco(new Vertice("Server"), new Vertice("Vicepresidenza"), 9);
        aggiungiArco(new Vertice("Server"), new Vertice("Scala1 Nord"), 4);
        aggiungiArco(new Vertice("Server"), new Vertice("Info2"), 4);

        // Costruisce gli archi uscenti dal vertice 'Info2'
        aggiungiArco(new Vertice("Info2"), new Vertice("Server"), 4);
        aggiungiArco(new Vertice("Info2"), new Vertice("Aula 23"), 4);

        // Costruisce gli archi uscenti dal vertice 'Aula 23'
        aggiungiArco(new Vertice("Aula 23"), new Vertice("Info2"), 4);
        aggiungiArco(new Vertice("Aula 23"), new Vertice("Aula 22"), 5);

        // Costruisce gli archi uscenti dal vertice 'Aula 22'
        aggiungiArco(new Vertice("Aula 22"), new Vertice("Aula 23"), 5);
        aggiungiArco(new Vertice("Aula 22"), new Vertice("Aula 17"), 3);
        aggiungiArco(new Vertice("Aula 22"), new Vertice("Aula 21"), 4);

        // Costruisce gli archi uscenti dal vertice 'Aula 21'
        aggiungiArco(new Vertice("Aula 21"), new Vertice("Aula 22"), 4);
        aggiungiArco(new Vertice("Aula 21"), new Vertice("Aula 18"), 4);
        aggiungiArco(new Vertice("Aula 21"), new Vertice("Aula 20"), 12);

        // Costruisce gli archi uscenti dal vertice 'Aula 17'
        aggiungiArco(new Vertice("Aula 17"), new Vertice("Aula 22"), 3);
        aggiungiArco(new Vertice("Aula 17"), new Vertice("Aula 18"), 4);

        // Costruisce gli archi uscenti dal vertice 'Aula 18'
        aggiungiArco(new Vertice("Aula 18"), new Vertice("Aula 17"), 4);
        aggiungiArco(new Vertice("Aula 18"), new Vertice("Aula 21"), 4);
        aggiungiArco(new Vertice("Aula 18"), new Vertice("Aula 19"), 12);

        // Costruisce gli archi uscenti dal vertice 'Aula 19'
        aggiungiArco(new Vertice("Aula 19"), new Vertice("Aula 18"), 12);
        aggiungiArco(new Vertice("Aula 19"), new Vertice("Aula 20"), 4);

        // Costruisce gli archi uscenti dal vertice 'Aula 20'
        aggiungiArco(new Vertice("Aula 20"), new Vertice("Aula 19"), 4);
        aggiungiArco(new Vertice("Aula 20"), new Vertice("Aula 21"), 12);

        // Costruisce gli archi uscenti dal vertice 'Segreteria'
        aggiungiArco(new Vertice("Segreteria"), new Vertice("Vicepresidenza"), 10);
        aggiungiArco(new Vertice("Segreteria"), new Vertice("Scala1 Est"), 10);
        aggiungiArco(new Vertice("Segreteria"), new Vertice("Aula 8"), 7);

        // Costruisce gli archi uscenti dal vertice 'Aula 8'
        aggiungiArco(new Vertice("Aula 8"), new Vertice("Segreteria"), 7);
        aggiungiArco(new Vertice("Aula 8"), new Vertice("Aula 9"), 5);

        // Costruisce gli archi uscenti dal vertice 'Aula 9'
        aggiungiArco(new Vertice("Aula 9"), new Vertice("Aula 8"), 5);
        aggiungiArco(new Vertice("Aula 9"), new Vertice("Aula 10"), 5);
        aggiungiArco(new Vertice("Aula 9"), new Vertice("Ele"), 4);

        // Costruisce gli archi uscenti dal vertice 'Ele'
        aggiungiArco(new Vertice("Ele"), new Vertice("Aula 9"), 4);
        aggiungiArco(new Vertice("Ele"), new Vertice("Info1"), 5);
        aggiungiArco(new Vertice("Ele"), new Vertice("Aula 10"), 4);

        // Costruisce gli archi uscenti dal vertice 'Aula 10'
        aggiungiArco(new Vertice("Aula 10"), new Vertice("Info1"), 3);
        aggiungiArco(new Vertice("Aula 10"), new Vertice("Aula 9"), 5);
        aggiungiArco(new Vertice("Aula 10"), new Vertice("Aula 11"), 5);
        aggiungiArco(new Vertice("Aula 10"), new Vertice("Ele"), 4);

        // Costruisce gli archi uscenti dal vertice 'Aula 11'
        aggiungiArco(new Vertice("Aula 11"), new Vertice("Aula 10"), 5);
        aggiungiArco(new Vertice("Aula 11"), new Vertice("Aula 12"), 5);

        // Costruisce gli archi uscenti dal vertice 'Info1'
        aggiungiArco(new Vertice("Info1"), new Vertice("Aula 10"), 3);
        aggiungiArco(new Vertice("Info1"), new Vertice("Ele"), 5);

        // Costruisce gli archi uscenti dal vertice 'Aula 12'
        aggiungiArco(new Vertice("Aula 12"), new Vertice("Aula 11"), 5);
        aggiungiArco(new Vertice("Aula 12"), new Vertice("Bagni1 Sud"), 4);

        // Costruisce gli archi uscenti dal vertice 'Bagni1 Sud'
        aggiungiArco(new Vertice("Bagni1 Sud"), new Vertice("Aula 12"), 4);
        aggiungiArco(new Vertice("Bagni1 Sud"), new Vertice("Scala1 Sud"), 5);

        // Costruisce gli archi uscenti dal vertice 'Scala1 Sud'
        // Primo piano
        aggiungiArco(new Vertice("Scala1 Sud"), new Vertice("Bagni1 Sud"), 5);
        aggiungiArco(new Vertice("Scala1 Sud"), new Vertice("Aula 13"), 2);
        // Secondo piano
        aggiungiArco(new Vertice("Scala1 Sud"), new Vertice("Scala2 Sud"), 6);
        aggiungiArco(new Vertice("Scala2 Sud"), new Vertice("Scala1 Sud"), 6);

        // Costruisce gli archi uscenti dal vertice 'Aula 13'
        aggiungiArco(new Vertice("Aula 13"), new Vertice("Scala1 Sud"), 2);
        aggiungiArco(new Vertice("Aula 13"), new Vertice("Aula 14"), 5);

        // Costruisce gli archi uscenti dal vertice 'Aula 14'
        aggiungiArco(new Vertice("Aula 14"), new Vertice("Aula 13"), 5);

        // Costruisce gli archi uscenti dal vertice 'Scala1 Nord'
        aggiungiArco(new Vertice("Scala1 Nord"), new Vertice("Server"), 4);

        // Costruisce gli archi uscenti dal vertice 'Scala1 Est'
        aggiungiArco(new Vertice("Scala1 Est"), new Vertice("Vicepresidenza"), 11);
        aggiungiArco(new Vertice("Scala1 Est"), new Vertice("Segreteria"), 10);
    }

    private void costruisciSecondoPiano() {
        // Costruisce i vertici
        aggiungiVertice(new Vertice("Aula 15"));
        aggiungiVertice(new Vertice("Aula 16"));
        // 'Scala2 Sud' creato e collegato al primo piano nel metodo 'costruisciPrimoPiano()'

        // Costruisce gli archi uscenti dal vertice 'Aula 16'
        aggiungiArco(new Vertice("Aula 16"), new Vertice("Aula 15"), 5);
        aggiungiArco(new Vertice("Aula 16"), new Vertice("Scala2 Sud"), 2);

        // Costruisce gli archi uscenti dal vertice 'Aula 15'
        aggiungiArco(new Vertice("Aula 15"), new Vertice("Aula 16"), 5);

        // Costruisce gli archi uscenti dal vertice 'Aula 15'
        aggiungiArco(new Vertice("Scala2 Sud"), new Vertice("Aula 16"), 2);
    }

    // Classe di supporto per la Priority Queue
    private static class NodoDistanza {
        Vertice vertice;
        int distanza;

        public NodoDistanza(Vertice vertice, int distanza) {
            this.vertice = vertice;
            this.distanza = distanza;
        }
    }
}
