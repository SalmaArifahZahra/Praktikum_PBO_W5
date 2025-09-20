/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.contract;

/**
 *
 * @author Dell
 */

public interface Taxable {
    double taxRate = 0.06;
    double calculateTax();
}