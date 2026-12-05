package org.example.prompt4.posle_poboljsanja.model;


import java.util.LinkedHashMap;
import java.util.Map;

public class Student {

    private String ime;
    private String prezime;
    private int starost;
    private String studijskiProgram;
    private Map<String, Integer> polozeniPredmeti;

    public Student(String ime, String prezime, int starost,
                   String studijskiProgram,
                   Map<String, Integer> polozeniPredmeti) {
        this.ime = ime;
        this.prezime = prezime;
        this.starost = starost;
        this.studijskiProgram = studijskiProgram;
        this.polozeniPredmeti = new LinkedHashMap<>(polozeniPredmeti);
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public int getStarost() {
        return starost;
    }

    public String getStudijskiProgram() {
        return studijskiProgram;
    }

    public Map<String, Integer> getPolozeniPredmeti() {
        return polozeniPredmeti;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Student:\n");
        sb.append("  ime: ").append(ime).append("\n");
        sb.append("  prezime: ").append(prezime).append("\n");
        sb.append("  starost: ").append(starost).append("\n");
        sb.append("  studijski program: ")
                .append(studijskiProgram).append("\n");
        sb.append("  polozeni predmeti:\n");

        for (Map.Entry<String, Integer> predmet :
                polozeniPredmeti.entrySet()) {
            sb.append("    ")
                    .append(predmet.getKey())
                    .append(": ")
                    .append(predmet.getValue())
                    .append("\n");
        }

        return sb.toString();
    }
}
