/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package id.ac.polban.main;
import id.ac.polban.model.Toy;
import id.ac.polban.model.Foods;
import id.ac.polban.model.Book;

/**
 *
 * @author Dell
 */
public class GoodTest {
    public static void main(String[] args) 
    {
        Foods food = new Foods("Instant Noodles", 5000, 350);
        Toy toy = new Toy("Lego Set", 150000, 7);
        Book book = new Book("Java Programming", 120000, "John Doe");

        System.out.println("--- Food ---");
        food.display();

        System.out.println("\n--- Toy ---");
        toy.display();

        System.out.println("\n--- Book ---");
        book.display();
    }
}