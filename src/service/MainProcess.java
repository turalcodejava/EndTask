package service;

import java.util.*;

import static service.MainProcessService.sc;

public class MainProcess {
    static List<String> list = List.of(
            "Receb oxumur",
            "Tural yaxsi oxumur amma isteyir nese oxusun",
            "Huseyn muellim isteyirki biz yaxsi oxuyaq");

    public static void mainProcess() {

        while (true) {
            System.out.println("1. Herf herf cap olunsun");
            System.out.println("2. Ilk herfler boyuk cap olunsun");
            System.out.println("3. Cumledeki herflerin sayina gore bax");
            System.out.println("4. Cumledeki butun sozlrin sayina bax");
            int choose = sc.nextInt();
            switch (choose) {
                case 1 -> MainProcessService.wordWord();
                case 2 -> MainProcessService.startWord();
                case 3-> MainProcessService.sentenceLength();
                case 4-> MainProcessService.allWord();
            }
        }


    }
}
