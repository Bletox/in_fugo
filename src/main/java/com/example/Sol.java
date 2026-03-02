/*
* File: Sol.java
* Author: Lengyel István
* Copyright: 2021, Lengyel István
* Group: Szoft I-N
* Date: 2026-03-02
* Github: https://github.com/istvan12345/
* Licenc: MIT
*/

package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sol {
    public void task01() {
        Scanner sc = new Scanner(System.in);
        List<String> targetList = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            String target = sc.nextLine();
            targetList.add(target);
        }
        sc.close();
        printTarget(targetList);
        startWrite(targetList);
    }

    //Írjon fügvényt, ami kiírja a lista elemeit
    public void printTarget(List<String> targeList) {
        for (int i = 0; i < targeList.size(); i++) {
            System.out.println(targeList.get(i));
        }
    }

    public void startWrite(List<String> targeList) {
        StringBuilder stringBuilder = new StringBuilder()
        for(String target: targeList) {
            stringBuilder.append(target);
            stringBuilder.append("\n");
        }
        String content = "";
        Storage.writeToFile(null);
    }
}
