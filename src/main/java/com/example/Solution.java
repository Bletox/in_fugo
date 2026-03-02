/*
* File: Solution.java
* Author: Lengyel István
* Copyright: 2021, Lengyel István
* Group: Szoft I-N
* Date: 2026-03-02
* Github: https://github.com/istvan12345/
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Solution {
    public void task01() {
        //Kérjük be vizsgaremekek céljait
        Scanner sc = new Scanner(System.in);
        String[] targetArray = new String[5];

        for(int i=0;i<5;i++) {
            System.out.print("Cél:");
            String target = sc.nextLine();
            targetArray[i] = target;
            }
        }
        public void printTargets(String[] targetArray) {
            for (int i = 0; i< targetArray.length; i++) {
                System.out.println(targetArray[i]);
            }
        }
        public void printTargets2(String[] targetArray) {
            for (int i = 0; i< targetArray.length; i++) {
                System.out.println(targetArray[i]);
            }      
        }
}