/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author nisrina
 */
public class MainImmutableStudent {
    public static void main(String[] args) {
        ImmutableStudent s1 = new ImmutableStudent("Nisrina", 90);
        s1.showInfo();

        ImmutableStudent s2 = s1.withAddedScore(15);
        s2.showInfo();

        System.out.println("Objek awal tidak berubah:");
        s1.showInfo();
    }
}
