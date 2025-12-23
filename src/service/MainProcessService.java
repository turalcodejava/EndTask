package service;

import java.util.Scanner;

import static service.MainProcess.list;

public class MainProcessService {
    static Scanner sc = new Scanner(System.in);

    public static void wordWord() {
        System.out.println("Hefr herf cap etme");
        list.forEach(s -> {
            String[] newArray = s.split(" ");
            StringBuilder newString = new StringBuilder();
            for (String newArra : newArray) {
                newString.append(newArra);
            }
            String[] newArray1 = newString.toString().split("");
            for (String newArra : newArray1) {
                System.out.println(newArra);
            }
        });
    }

    public static void startWord() {
        System.out.println("Herf sozun bash herfi boyuk");
        list.forEach(s -> {
            String[] newArray = s.split(" ");
            for (String newArra : newArray) {
                String[] letters = newArra.split("");
                letters[0] = letters[0].toUpperCase();
                StringBuilder result = new StringBuilder();
                for (String letter : letters) {
                    result.append(letter);
                }
                System.out.println(result);
            }
        });
    }

    public static void sentenceLength() {
        System.out.println("Cumlenin uzunlugu");
        System.out.println("Hansi uzunluqda cumleleri isteyirsiniz?");
        int number = sc.nextInt();
        list.forEach(s -> {
            if (s.replaceAll("\\s", "").length() >= number) {
                System.out.println(s);
            }
        });
    }


    public static void allWord(){
        list.forEach(s->{
                System.out.println(s.replaceAll("\\s", "").length());
        });
    }
}
