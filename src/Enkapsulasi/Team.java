/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author nisrina
 */

import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<StudentV2> members = new ArrayList<>();

    public void addMember(StudentV2 s) {
        members.add(s);
    }

    public List<StudentV2> getMembers() {
        return new ArrayList<>(members);
    }

    public void showTeam() {
        System.out.println("Daftar Anggota Tim:");
        for (StudentV2 s : members) {
            s.showInfo();
        }
    }
}
