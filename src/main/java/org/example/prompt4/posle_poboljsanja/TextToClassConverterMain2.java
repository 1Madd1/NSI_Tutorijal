package org.example.prompt4.posle_poboljsanja;

import org.example.prompt4.posle_poboljsanja.model.Student;
import org.example.prompt4.posle_poboljsanja.util.TextToStudentClassConverter;

import java.util.List;

public class TextToClassConverterMain2 {
    public static void main(String[] args) {

        String filePath = "E:\\Djordje\\elfak\\Master\\NSI\\Tutorijal\\NSI_Tutorijal\\src\\main\\java\\org\\example\\prompt4\\posle_poboljsanja\\data\\studenti.txt";

        List<Student> studenti =
                TextToStudentClassConverter.convert(filePath);

        for (Student student : studenti) {
            System.out.println(student);
        }
    }
}
