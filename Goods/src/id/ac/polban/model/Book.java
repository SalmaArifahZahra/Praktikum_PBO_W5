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
public class Book extends Goods implements Taxable {

    private String author;

    //Contructor
    public Book(String description, double price, String author) {
        super(description, price);
        this.author = author;
    }

    // Getter
    public String getAuthor() {
        return author;
    }

    // Setter
    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Tax: " + calculateTax());
    }

}
