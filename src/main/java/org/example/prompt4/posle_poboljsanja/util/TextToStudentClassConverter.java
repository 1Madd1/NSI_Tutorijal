package org.example.prompt4.posle_poboljsanja.util;


import org.example.prompt4.posle_poboljsanja.model.Student;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TextToStudentClassConverter {

    public static List<Student> convert(String filePath) {

        List<Student> studenti = new ArrayList<>();

        // Evidencija predmeta koji su se prethodno pojavili
        Set<String> poznatiPredmeti = new LinkedHashSet<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                // Razdvajanje atributa po ;
                // -1 cuva i prazne atribute na kraju reda
                String[] atributi = line.split(";", -1);

                // Uklanjanje praznog elementa nastalog zbog zavrsnog ;
                if (atributi.length > 0 &&
                        atributi[atributi.length - 1].trim().isEmpty()) {

                    atributi = java.util.Arrays.copyOf(
                            atributi, atributi.length - 1
                    );
                }

                // Student mora imati tacno 5 atributa
                if (atributi.length != 5) {
                    continue;
                }

                String ime = atributi[0].trim();
                String prezime = atributi[1].trim();
                String starostString = atributi[2].trim();
                String studijskiProgram = atributi[3].trim();
                String predmetiString = atributi[4].trim();

                // Provera obaveznih atributa
                if (ime.isEmpty() ||
                        prezime.isEmpty() ||
                        starostString.isEmpty() ||
                        studijskiProgram.isEmpty()) {
                    continue;
                }

                Set<String> validniProgrami = Set.of(
                        "racunarstvo i informatika",
                        "elektronika",
                        "elektronske komponente i mikrosistemi",
                        "komunikacije i informacione tehnologije"
                );

                if (!validniProgrami.contains(studijskiProgram)) {
                    continue;
                }

                // Provera starosti
                int starost;

                try {
                    starost = Integer.parseInt(starostString);
                } catch (NumberFormatException e) {
                    continue;
                }

                if (starost <= 16) {
                    continue;
                }

                // Provera formata liste predmeta
                if (!predmetiString.startsWith("[") ||
                        !predmetiString.endsWith("]")) {
                    continue;
                }

                // Uklanjanje uglastih zagrada
                String sadrzajListe = predmetiString.substring(
                        1, predmetiString.length() - 1
                ).trim();

                if (sadrzajListe.isEmpty()) {
                    continue;
                }

                // Mapa validnih polozenih predmeta
                Map<String, Integer> polozeniPredmeti =
                        new LinkedHashMap<>();

                // Razdvajanje predmeta po zarezu
                String[] predmeti = sadrzajListe.split(",");

                for (String predmet : predmeti) {

                    predmet = predmet.trim();

                    // Preskakanje praznih elemenata
                    if (predmet.isEmpty()) {
                        continue;
                    }

                    // Razdvajanje naziva predmeta i ocene
                    String[] delovi = predmet.split(":");

                    if (delovi.length != 2) {
                        continue;
                    }

                    String nazivPredmeta = delovi[0].trim();
                    String ocenaString = delovi[1].trim();

                    if (nazivPredmeta.isEmpty() ||
                            ocenaString.isEmpty()) {
                        continue;
                    }

                    int ocena;

                    try {
                        ocena = Integer.parseInt(ocenaString);
                    } catch (NumberFormatException e) {
                        continue;
                    }

                    // Ocena mora biti od 6 do 10
                    if (ocena < 6 || ocena > 10) {
                        continue;
                    }

                    // Provera evidencije predmeta
                    if (poznatiPredmeti.contains(nazivPredmeta)) {

                        polozeniPredmeti.put(nazivPredmeta, ocena);

                    } else {

                        // Prvo pojavljivanje predmeta
                        poznatiPredmeti.add(nazivPredmeta);
                        polozeniPredmeti.put(nazivPredmeta, ocena);
                    }
                }

                // Student mora imati barem jedan validan predmet
                if (polozeniPredmeti.isEmpty()) {
                    continue;
                }

                // Kreiranje objekta Student
                Student student = new Student(
                        ime,
                        prezime,
                        starost,
                        studijskiProgram,
                        polozeniPredmeti
                );

                studenti.add(student);
            }

        } catch (IOException e) {
            System.out.println(
                    "Greska prilikom citanja fajla: " + e.getMessage()
            );
        }

        return studenti;
    }
}
