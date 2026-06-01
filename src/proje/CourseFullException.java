/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proje;

// Custom Exception: thrown when course capacity is full


public class CourseFullException extends Exception {
    public CourseFullException(String message) {
        super(message);
    }
}
