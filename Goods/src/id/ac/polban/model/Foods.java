/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author Dell
 */

public class Foods extends Goods {
    private int calories;

    // Constructor
    public Foods(String description, double price, int calories) {
        super(description, price);
        this.calories = calories;
    }

    // Getter
    public int getCalories() 
    { 
        return calories; 
    }
    
    // Setter
    public void setCalories(int calories) 
    { 
        this.calories = calories; 
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Calories: " + calories);
    }
}
