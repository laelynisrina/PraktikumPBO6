/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author nisrina
 */
import java.util.List;

public class MainTeam {
    public static void main(String[] args) {
        Team t1 = new Team();
        t1.addMember(new StudentV2("Lina", 80));
        t1.addMember(new StudentV2("Rina", 90));

        t1.showTeam();

        List<StudentV2> temp = t1.getMembers();
        temp.clear();

        System.out.println("\nSetelah mencoba ubah list luar, tim asli tetap:");
        t1.showTeam();
    }
}
