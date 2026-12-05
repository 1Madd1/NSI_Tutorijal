package org.example.prompt4.pre_poboljsanja.utils;

import org.example.prompt4.pre_poboljsanja.model.Student;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TextToStudentClassConverter {

    public static List<Student> convert(String filePath)
            throws IOException {

        List<Student> studenti = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                // Izdvajanje liste polozenih predmeta
                int pocetakListe = line.indexOf('[');
                int krajListe = line.lastIndexOf(']');

                if (pocetakListe == -1 || krajListe == -1
                        || krajListe < pocetakListe) {
                    throw new IllegalArgumentException(
                            "Neispravan format reda: " + line);
                }

                // Deo reda pre liste predmeta
                String osnovniPodaci =
                        line.substring(0, pocetakListe);

                // Deo reda unutar uglastih zagrada
                String predmetiString =
                        line.substring(pocetakListe + 1, krajListe);

                // Uklanjanje poslednjeg znaka ;
                osnovniPodaci = osnovniPodaci.trim();

                if (osnovniPodaci.endsWith(";")) {
                    osnovniPodaci = osnovniPodaci.substring(
                            0, osnovniPodaci.length() - 1);
                }

                // Razdvajanje osnovnih atributa
                String[] podaci = osnovniPodaci.split(";");

                if (podaci.length != 4) {
                    throw new IllegalArgumentException(
                            "Student mora imati 4 osnovna atributa: "
                                    + line);
                }

                String ime = podaci[0].trim();
                String prezime = podaci[1].trim();
                int starost = Integer.parseInt(podaci[2].trim());
                String studijskiProgram = podaci[3].trim();

                // Kreiranje mape polozenih predmeta
                Map<String, Integer> predmeti = new LinkedHashMap<>();

                if (!predmetiString.trim().isEmpty()) {

                    String[] listaPredmeta =
                            predmetiString.split(";");

                    for (String predmet : listaPredmeta) {

                        predmet = predmet.trim();

                        if (predmet.isEmpty()) {
                            continue;
                        }

                        String[] delovi = predmet.split(":");

                        if (delovi.length != 2) {
                            throw new IllegalArgumentException(
                                    "Neispravan format predmeta: "
                                            + predmet);
                        }

                        String nazivPredmeta = delovi[0].trim();
                        int ocena = Integer.parseInt(delovi[1].trim());

                        predmeti.put(nazivPredmeta, ocena);
                    }
                }

                // Kreiranje objekta Student
                Student student = new Student(
                        ime,
                        prezime,
                        starost,
                        studijskiProgram,
                        predmeti
                );

                studenti.add(student);
            }
        }

        return studenti;
    }
}
