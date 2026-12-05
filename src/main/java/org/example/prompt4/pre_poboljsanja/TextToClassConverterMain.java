package org.example.prompt4.pre_poboljsanja;


import org.example.prompt4.pre_poboljsanja.model.Student;
import org.example.prompt4.pre_poboljsanja.utils.TextToStudentClassConverter;

import java.io.IOException;
import java.util.List;

public class TextToClassConverterMain {

    public static void main(String[] args) {

        try {

            List<Student> studenti =
                    TextToStudentClassConverter.convert("E:\\Djordje\\elfak\\Master\\NSI\\Tutorijal\\NSI_Tutorijal\\src\\main\\java\\org\\example\\prompt4\\pre_poboljsanja\\studenti.txt");

            for (Student student : studenti) {
                System.out.println(student);
            }

        } catch (IOException e) {
            System.out.println("Greska pri citanju fajla: "
                    + e.getMessage());
        }
    }
}
