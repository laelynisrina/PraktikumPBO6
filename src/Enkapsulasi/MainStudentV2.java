/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author sandybhakti
 */
public class MainStudentV2 {
    public static void main(String[] args) {
        StudentV2 s2 = new StudentV2("Rina", 80);
        s2.showInfo();

        s2.addScore(40);
        s2.showInfo();

        s2.reduceScore(150);
        s2.showInfo();
    }
}
