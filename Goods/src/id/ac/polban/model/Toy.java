/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

import id.ac.polban.contract.Taxable;

/**
 *
 * @author Dell
 */
public class Toy extends Goods implements Taxable {

    private int minimumAge;

    // Constructor
    public Toy(String description, double price, int minimunAge) {
        super(description, price);
        this.minimumAge = 7;
    }

    // Getter
    public int getminimumAge() {
        return minimumAge;
    }

    // Setter
    public void setminimumAge(int minimumAge) {
        this.minimumAge = minimumAge;
    }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Minimum Age: " + minimumAge);
        System.out.println("Tax: " + calculateTax());
    }

}
