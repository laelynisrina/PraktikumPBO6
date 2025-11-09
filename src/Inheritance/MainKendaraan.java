/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author nisrina
 */


class Vehicle {
    String brand;

    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println(brand + " car starts with key ignition");
    }
}
         
class Motorcycle extends Vehicle {
    @Override
    void start() {
        System.out.println(brand + " motorcycle starts with electric starter");
    }
}

// Main class
public class MainKendaraan {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car(),
            new Motorcycle()
        };

        vehicles[0].brand = "Toyota";
        vehicles[1].brand = "Honda";

        for (Vehicle v : vehicles) {
            v.start(); // memanggil versi start() masing-masing
        }
    }
}

