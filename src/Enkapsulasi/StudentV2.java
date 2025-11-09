/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author nisrina
 */
public class StudentV2 {
    private String name;
    private int score;

    public StudentV2(String name, int score) {
        this.name = name;
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 dan 100");
        }
        this.score = score;
    }

    public void addScore(int delta) {
        if (score + delta > 100) score = 100;
        else score += delta;
    }

    public void reduceScore(int delta) {
        if (score - delta < 0) score = 0;
        else score -= delta;
    }

    public void showInfo() {
        System.out.println("Nama: " + name + ", Nilai: " + score);
    }
}
