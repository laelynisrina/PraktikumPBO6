/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author nisrina
 */
public class MainStudent {
    public static void main(String[] args) {
        Student s1 = new Student("Nisrina", 95);
        s1.showInfo();

        try {
            s1.setScore(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
